package com.workshop.repair.infrastructure.persistence;

import com.workshop.repair.domain.model.Technician;
import com.workshop.repair.domain.repository.TechnicianRepository;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcTechnicianRepository implements TechnicianRepository {

    private static final RowMapper<Technician> TECHNICIAN_ROW_MAPPER = (rs, rowNum) -> new Technician(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getString("specialization")
    );

    private final JdbcClient jdbcClient;

    public JdbcTechnicianRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Technician save(Technician technician) {
        jdbcClient.sql("""
                        INSERT INTO technicians (id, name, specialization)
                        VALUES (:id, :name, :specialization)
                        ON CONFLICT (id) DO UPDATE SET
                            name = EXCLUDED.name,
                            specialization = EXCLUDED.specialization
                        """)
                .param("id", technician.id())
                .param("name", technician.name())
                .param("specialization", technician.specialization())
                .update();
        return technician;
    }

    @Override
    public Optional<Technician> findById(Long id) {
        return jdbcClient.sql("SELECT id, name, specialization FROM technicians WHERE id = :id")
                .param("id", id)
                .query(TECHNICIAN_ROW_MAPPER)
                .optional();
    }

    @Override
    public boolean existsById(Long id) {
        Boolean exists = jdbcClient.sql("SELECT EXISTS (SELECT 1 FROM technicians WHERE id = :id)")
                .param("id", id)
                .query(Boolean.class)
                .single();
        return Boolean.TRUE.equals(exists);
    }

    @Override
    public List<Technician> findAll() {
        return jdbcClient.sql("SELECT id, name, specialization FROM technicians ORDER BY id")
                .query(TECHNICIAN_ROW_MAPPER)
                .list();
    }
}
