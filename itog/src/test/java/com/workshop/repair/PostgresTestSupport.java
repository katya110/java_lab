package com.workshop.repair;

import io.zonky.test.db.postgres.embedded.EmbeddedPostgres;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.testcontainers.DockerClientFactory;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.concurrent.atomic.AtomicInteger;

public final class PostgresTestSupport {

    private static final AtomicInteger DB_SEQUENCE = new AtomicInteger(1);
    private static volatile PostgresServer server;

    private PostgresTestSupport() {
    }

    public static void registerIsolatedDatabase(DynamicPropertyRegistry registry) {
        DatabaseConfig db = createIsolatedDatabase();
        registry.add("spring.datasource.url", db::jdbcUrl);
        registry.add("spring.datasource.username", db::username);
        registry.add("spring.datasource.password", db::password);
    }

    public static DatabaseConfig createIsolatedDatabase() {
        if (Boolean.getBoolean("repair.test.external-postgres")) {
            return createExternalSchemaDatabase();
        }
        PostgresServer running = ensureServerStarted();
        String dbName = "repair_test_" + DB_SEQUENCE.getAndIncrement();
        try (Connection connection = DriverManager.getConnection(
                running.adminJdbcUrl(),
                running.username(),
                running.password()
        ); Statement statement = connection.createStatement()) {
            statement.execute("CREATE DATABASE " + dbName);
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to create isolated PostgreSQL database " + dbName, ex);
        }
        String isolatedUrl = "jdbc:postgresql://" + running.host() + ":" + running.port() + "/" + dbName;
        return new DatabaseConfig(isolatedUrl, running.username(), running.password());
    }

    private static DatabaseConfig createExternalSchemaDatabase() {
        String baseUrl = envOrDefault("REPAIR_DB_URL", "jdbc:postgresql://localhost:5432/repair_db");
        String username = envOrDefault("REPAIR_DB_USERNAME", "repair");
        String password = envOrDefault("REPAIR_DB_PASSWORD", "repair");
        String schemaName = "repair_test_" + DB_SEQUENCE.getAndIncrement();

        try (Connection connection = DriverManager.getConnection(baseUrl, username, password);
             Statement statement = connection.createStatement()) {
            statement.execute("CREATE SCHEMA IF NOT EXISTS " + schemaName);
        } catch (SQLException ex) {
            throw new IllegalStateException("Failed to create schema " + schemaName + " on external PostgreSQL", ex);
        }

        String separator = baseUrl.contains("?") ? "&" : "?";
        return new DatabaseConfig(baseUrl + separator + "currentSchema=" + schemaName, username, password);
    }

    private static synchronized PostgresServer ensureServerStarted() {
        if (server != null) {
            return server;
        }
        if (DockerClientFactory.instance().isDockerAvailable()) {
            PostgreSQLContainer container = new PostgreSQLContainer("postgres:17-alpine")
                    .withDatabaseName("postgres")
                    .withUsername("postgres")
                    .withPassword("postgres");
            container.start();
            Runtime.getRuntime().addShutdownHook(new Thread(container::stop));
            server = new PostgresServer(
                    container.getHost(),
                    container.getMappedPort(PostgreSQLContainer.POSTGRESQL_PORT),
                    container.getJdbcUrl(),
                    container.getUsername(),
                    container.getPassword()
            );
            return server;
        }

        try {
            EmbeddedPostgres embedded = EmbeddedPostgres.builder().start();
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                try {
                    embedded.close();
                } catch (IOException ignored) {
                }
            }));
            String adminUrl = embedded.getJdbcUrl("postgres", "postgres");
            server = new PostgresServer("localhost", embedded.getPort(), adminUrl, "postgres", "postgres");
            return server;
        } catch (IOException ex) {
            throw new UncheckedIOException("Failed to start EmbeddedPostgres fallback server", ex);
        }
    }

    private static String envOrDefault(String name, String fallback) {
        String value = System.getenv(name);
        return value != null && !value.isBlank() ? value : fallback;
    }

    private record PostgresServer(String host, int port, String adminJdbcUrl, String username, String password) {
    }

    public record DatabaseConfig(String jdbcUrl, String username, String password) {
    }
}
