# Repair Service (Система приёма устройств в ремонт + PostgreSQL)

Spring Boot 4.x приложение для регистрации заявок на ремонт устройств, назначения мастеров, отслеживания сроков (SLA), контроля просрочек, формирования отчётов о загрузке мастерской и хранения состояния в PostgreSQL.

---

## Технологический стек

- **JDK 25** (`maven.compiler.release=25`, без preview-функций)
- **Maven**
- **Spring Boot `4.2.0`** (версия зафиксирована в `pom.xml` через `spring-boot-starter-parent`)
- **PostgreSQL** (`Spring JDBC` / `JdbcClient`, транзакции `PlatformTransactionManager`, драйвер PostgreSQL)
- **JUnit Jupiter** + **Testcontainers** (`PostgreSQL` / `JUnit Jupiter`) с автоматическим fallback на **Embedded PostgreSQL** (`io.zonky.test:embedded-postgres`), если Docker недоступен

---

## Архитектура проекта (Onion / Clean Architecture)

Зависимости направлены **строго снаружи внутрь**: внутренние пакеты (`domain` и `application`) используют только стандартный Java API (`java.*`) и собственные типы — без зависимостей на Spring, SQL/JDBC, Jackson, Jakarta Validation или HTTP DTO.

```text
itog/
├── pom.xml
├── docker-compose.yml
├── README.md
└── src/
    ├── main/
    │   ├── java/com/workshop/repair/
    │   │   ├── RepairServiceApplication.java                        # Точка входа Spring Boot
    │   │   ├── domain/                                              # ВНУТРЕННИЙ СЛОЙ: доменная модель, порты, исключения
    │   │   │   ├── model/
    │   │   │   │   ├── RepairTicket.java                            # Неизменяемая доменная модель + правила переходов, SLA и просрочки
    │   │   │   │   ├── Technician.java                              # Модель мастера
    │   │   │   │   ├── TicketPriority.java                          # Приоритет: URGENT, NORMAL
    │   │   │   │   └── TicketStatus.java                            # Статусы: RECEIVED, IN_PROGRESS, READY, ISSUED
    │   │   │   ├── repository/
    │   │   │   │   ├── TicketRepository.java                        # Порт репозитория заявок (включая атомарный update)
    │   │   │   │   └── TechnicianRepository.java                    # Порт репозитория мастеров
    │   │   │   └── exception/
    │   │   │       ├── ErrorCode.java                               # Коды ошибок API (INVALID_REQUEST, TICKET_NOT_FOUND, ...)
    │   │   │       ├── DomainException.java
    │   │   │       ├── InvalidRequestException.java
    │   │   │       ├── TicketNotFoundException.java
    │   │   │       ├── TechnicianNotFoundException.java
    │   │   │       └── InvalidTransitionException.java
    │   │   ├── application/                                         # ПРИКЛАДНОЙ СЛОЙ: сценарии использования (без Spring)
    │   │   │   ├── SlaSettings.java                                 # Настройки длительности SLA для приоритетов
    │   │   │   ├── TicketApplicationService.java                    # Приём, просмотр, фильтрация/сортировка, смена статуса
    │   │   │   ├── WorkloadReport.java                              # Доменный результат отчёта о загрузке
    │   │   │   └── WorkloadReportService.java                       # Агрегация загрузки через Stream API
    │   │   ├── infrastructure/                                      # ВНЕШНИЙ СЛОЙ: Spring-конфигурация, PostgreSQL JDBC
    │   │   │   ├── config/
    │   │   │   │   ├── SlaProperties.java                           # @ConfigurationProperties(prefix = "repair.sla") + валидация
    │   │   │   │   ├── WorkshopConfiguration.java                   # @Bean Clock, SlaSettings, сервисы
    │   │   │   │   └── DemoDataInitializer.java                     # Идемпотентная инициализация мастеров и заявок при старте
    │   │   │   └── persistence/
    │   │   │       ├── JdbcTicketRepository.java                    # @Repository PostgreSQL (JdbcClient + SELECT ... FOR UPDATE + условный UPDATE)
    │   │   │       └── JdbcTechnicianRepository.java                # @Repository PostgreSQL (JdbcClient)
    │   │   └── web/                                                 # ВНЕШНИЙ СЛОЙ: REST API и Problem Details
    │   │       ├── TicketController.java                            # /tickets endpoints
    │   │       ├── ReportController.java                            # /reports/workload
    │   │       ├── TicketMapper.java                                # @Component маппер RepairTicket -> TicketResponse
    │   │       ├── GlobalExceptionHandler.java                      # @RestControllerAdvice -> RFC 9457 ProblemDetail + code
    │   │       └── dto/
    │   │           ├── CreateTicketRequest.java
    │   │           ├── UpdateTicketStatusRequest.java
    │   │           ├── TicketResponse.java
    │   │           └── WorkloadReportResponse.java
    │   └── resources/
    │       ├── application.yml                                      # Настройки DataSource, инициализации schema.sql, порта и SLA
    │       └── schema.sql                                           # SQL-схема таблиц technicians, repair_tickets и sequence
    └── test/java/com/workshop/repair/
        ├── PostgresTestSupport.java                                 # Поддержка Testcontainers PostgreSQL (с fallback на Embedded Postgres) и профилем external-postgres
        ├── application/
        │   ├── InMemoryTechnicianRepository.java                    # Test double для unit-тестов без Spring
        │   ├── InMemoryTicketRepository.java                        # Test double для unit-тестов без Spring
        │   └── TicketAndWorkloadUnitTest.java                       # Unit-тесты без Spring с фиксированным Clock
        ├── web/
        │   └── TicketControllerWebTest.java                         # @WebMvcTest + MockMvc (201 + Location, смена статуса, 400/404/409 + code)
        ├── TicketIntegrationTest.java                               # @SpringBootTest на реальном PostgreSQL (сквозной HTTP-сценарий и ошибки)
        ├── SlaOverrideIntegrationTest.java                          # @SpringBootTest на PostgreSQL с переопределением repair.sla.urgent=4h
        ├── SlaPropertiesValidationTest.java                       # ApplicationContextRunner: отказ старта при невалидном SLA
        ├── ConcurrentAssignmentTest.java                            # Многопоточный тест гонки на назначение мастера на реальном PostgreSQL
        └── TicketPersistenceRestartIntegrationTest.java             # Перезапуск Spring-контекста поверх той же БД: сохранение мастера, статуса и dueAt
```

---

## Зависимости в `pom.xml`

Родительский POM: `org.springframework.boot:spring-boot-starter-parent:4.2.0` — фиксирует версии всех совместимых библиотек Spring Boot 4.x, PostgreSQL-драйвера и Testcontainers 2.x.

| Зависимость | Область (`scope`) | Назначение |
| --- | --- | --- |
| `spring-boot-starter-webmvc` | `compile` | Встроенный Tomcat 11, Spring MVC (`@RestController`, `@RestControllerAdvice`), JSON-сериализация и поддержка `ProblemDetail` (RFC 9457). |
| `spring-boot-starter-validation` | `compile` | Jakarta Bean Validation (`@NotBlank`, `@NotNull`, `@Valid`) для валидации входных HTTP DTO на внешнем слое. |
| `spring-boot-starter-jdbc` | `compile` | Spring JDBC, `JdbcClient`, пул соединений HikariCP, управление транзакциями (`PlatformTransactionManager` / `TransactionTemplate`) и инициализация `schema.sql`. |
| `org.postgresql:postgresql` | `runtime` | Официальный JDBC-драйвер PostgreSQL (`42.7.14` из BOM Spring Boot 4.2.0) для подключения к БД в runtime и тестах. |
| `spring-boot-starter-test` | `test` | JUnit Jupiter, AssertJ, Mockito, Spring TestContext Framework, `@SpringBootTest` и `ApplicationContextRunner`. |
| `spring-boot-starter-webmvc-test` | `test` | Модульный тестовый стартер Spring Boot 4.x для slice-тестов веб-слоя (`@WebMvcTest` и `MockMvc`). |
| `spring-boot-resttestclient` | `test` | Стартер Spring Boot 4.x с `RestTestClient` и `@AutoConfigureRestTestClient` для HTTP-интеграционных тестов. |
| `spring-boot-testcontainers` | `test` | Интеграция Testcontainers со Spring Boot для тестового жизненного цикла контейнеров. |
| `org.testcontainers:testcontainers-postgresql` | `test` | Модуль Testcontainers 2.x (`2.0.5`) для запуска изолированного контейнера PostgreSQL в интеграционных тестах. |
| `org.testcontainers:testcontainers-junit-jupiter` | `test` | Интеграция Testcontainers с JUnit Jupiter. |
| `io.zonky.test:embedded-postgres` (`2.2.3`) | `test` | Локальный реальный PostgreSQL-процесс без Docker: используется в `PostgresTestSupport` автоматически как fallback, если на машине не установлен или не запущен Docker. |

Плагин `spring-boot-maven-plugin` собирает исполняемый JAR (`target/repair-service-1.0.0.jar`).

---

## База данных PostgreSQL и SQL-схема

### Схема БД (`src/main/resources/schema.sql`)

Скрипт выполняется при старте приложения (`spring.sql.init.mode: always`) идемпотентно благодаря `IF NOT EXISTS`:

- `technicians`: `id BIGINT PRIMARY KEY`, `name VARCHAR(255) NOT NULL`, `specialization VARCHAR(255) NOT NULL`.
- `repair_ticket_seq`: последовательность PostgreSQL для генерации уникальных `id` заявок, сохраняющаяся между перезапусками.
- `repair_tickets`:
  - `id BIGINT PRIMARY KEY DEFAULT nextval('repair_ticket_seq')`
  - `device_name VARCHAR(255) NOT NULL`
  - `issue_description TEXT NOT NULL`
  - `priority VARCHAR(16) NOT NULL CHECK (priority IN ('NORMAL', 'URGENT'))`
  - `status VARCHAR(16) NOT NULL CHECK (status IN ('RECEIVED', 'IN_PROGRESS', 'READY', 'ISSUED'))`
  - `received_at TIMESTAMPTZ NOT NULL`
  - `due_at TIMESTAMPTZ NOT NULL`
  - `technician_id BIGINT NULL REFERENCES technicians (id)`
  - `resolution TEXT NULL`

Атомарное назначение мастера в `JdbcTicketRepository.updateAtomically(...)` выполняется внутри транзакции (`TransactionTemplate`):
1. `SELECT ... FROM repair_tickets WHERE id = :id FOR UPDATE` блокирует строку в PostgreSQL до завершения транзакции.
2. Применяется доменная логика `RepairTicket` (повторный поток после разблокировки видит уже `IN_PROGRESS` и выбрасывает `InvalidTransitionException` -> HTTP `409 INVALID_TRANSITION`).
3. Выполняется условный запрос `UPDATE repair_tickets SET status = :newStatus, technician_id = :technicianId, resolution = :resolution WHERE id = :id AND status = :expectedStatus` с проверкой `rowsAffected == 1`.

### Запуск PostgreSQL для работы приложения

#### Вариант 1: через Docker Compose (`docker-compose.yml`)

```bash
docker compose up -d
```

Поднимется PostgreSQL 17 на `localhost:5432` с базой `repair_db`, пользователем `repair` и паролем `repair`.

#### Вариант 2: локальный PostgreSQL (без Docker)

Создайте пользователя и базу данных (например, через `psql -U postgres`):

```sql
CREATE USER repair WITH PASSWORD 'repair';
CREATE DATABASE repair_db OWNER repair;
```

При других параметрах подключения переопределите переменные окружения:

```bash
export REPAIR_DB_URL=jdbc:postgresql://localhost:5432/repair_db
export REPAIR_DB_USERNAME=repair
export REPAIR_DB_PASSWORD=repair
```

---

## Сборка, запуск и тестирование

Укажите `JAVA_HOME` на установленный JDK 25:

```bash
export JAVA_HOME=/home/ekaterina/.jdks/jdk-25.0.5.1+2
export PATH="$JAVA_HOME/bin:$PATH"
```

### Полная сборка и прогон всех тестов (`mvn clean verify`)

По умолчанию `PostgresTestSupport` использует Testcontainers (если Docker доступен) либо автоматически запускает локальный процесс `EmbeddedPostgres` (если Docker отсутствует):

```bash
mvn clean verify
```

### Прогон тестов с профилем `-Pexternal-postgres` (против заранее поднятого PostgreSQL)

Если нужно прогнать интеграционные тесты против уже запущенного внешнего PostgreSQL (например, из `docker compose up -d` или локального PostgreSQL 18):

```bash
REPAIR_DB_URL=jdbc:postgresql://localhost:5432/repair_db \
REPAIR_DB_USERNAME=repair \
REPAIR_DB_PASSWORD=repair \
mvn clean verify -Pexternal-postgres
```

### Сборка и запуск приложения

```bash
mvn clean package -DskipTests
java -jar target/repair-service-1.0.0.jar
```

### Запуск с переопределением `repair.sla.urgent=4h` без пересборки

```bash
java -jar target/repair-service-1.0.0.jar --repair.sla.urgent=4h
```

Или через переменную окружения:

```bash
REPAIR_SLA_URGENT=4h java -jar target/repair-service-1.0.0.jar
```

При таком запуске новая срочная заявка (`URGENT`) получит `dueAt = receivedAt + 4h`, а обычная (`NORMAL`) — `dueAt = receivedAt + 48h`.

---

## Идемпотентные демонстрационные данные при старте

`DemoDataInitializer` выполняется в транзакции. Если таблицы `technicians` и `repair_tickets` пусты, создаются стартовые данные; при повторном запуске приложения на той же БД существующие записи не дублируются и не затираются.

### Мастера (`technicians`)

| ID | Имя (`name`) | Специализация (`specialization`) |
| --- | --- | --- |
| `1` | `Alexey Petrov` | `Laptops and Smartphones` |
| `2` | `Maria Ivanova` | `Consoles and Audio` |

### Стартовые заявки (`repair_tickets`)

| ID | Устройство (`device_name`) | Приоритет | Статус | Мастер / Решение |
| --- | --- | --- | --- | --- |
| `1` | `MacBook Pro 14` | `URGENT` | `RECEIVED` | Свободна для назначения мастера |
| `2` | `PlayStation 5` | `NORMAL` | `IN_PROGRESS` | `technicianId = 1` |
| `3` | `Sony WH-1000XM5` | `NORMAL` | `READY` | `technicianId = 2`, `resolution = "Replaced left speaker driver and verified ANC calibration"` |

---

## Примеры `curl`-запросов

### 1. Полная цепочка от приёма до выдачи и отчёта

1. **Просмотр очереди**:

```bash
curl -s http://localhost:8080/tickets
```

2. **Приём новой заявки (`201 Created` + заголовок `Location`)**:

```bash
curl -i -X POST http://localhost:8080/tickets \
  -H "Content-Type: application/json" \
  -d '{
    "deviceName": "ThinkPad X1 Carbon",
    "issueDescription": "Does not power on after liquid spill",
    "priority": "URGENT"
  }'
```

Допустим, создалась заявка `id = 4` (`Location: /tickets/4`).

3. **Чтение заявки по ID**:

```bash
curl -s http://localhost:8080/tickets/4
```

4. **Фильтрация по статусу и приоритету совместно**:

```bash
curl -s "http://localhost:8080/tickets?status=RECEIVED&priority=URGENT"
```

5. **Назначение мастера (`RECEIVED -> IN_PROGRESS`)**:

```bash
curl -i -X PATCH http://localhost:8080/tickets/4/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "IN_PROGRESS",
    "technicianId": 1
  }'
```

6. **Завершение ремонта (`IN_PROGRESS -> READY`)**:

```bash
curl -i -X PATCH http://localhost:8080/tickets/4/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "READY",
    "resolution": "Ultrasonic cleaning and replaced power IC"
  }'
```

7. **Выдача клиенту (`READY -> ISSUED`)**:

```bash
curl -i -X PATCH http://localhost:8080/tickets/4/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "ISSUED"
  }'
```

8. **Отчёт о загрузке мастерской (`GET /reports/workload`)**:

```bash
curl -s http://localhost:8080/reports/workload
```

### 2. Проверка сохранения данных после перезапуска приложения

1. Создайте заявку и назначьте мастера (`PATCH /tickets/4/status` со статусом `IN_PROGRESS` и `technicianId = 1`), запомните значения `dueAt`, `technicianId` и `status` из ответа `GET /tickets/4`.
2. Остановите процесс (`Ctrl+C`) и запустите его повторно на той же БД PostgreSQL (можно с другим `--repair.sla.urgent=4h`):
   ```bash
   java -jar target/repair-service-1.0.0.jar --repair.sla.urgent=4h
   ```
3. Проверьте `curl -s http://localhost:8080/tickets/4` и `curl -s http://localhost:8080/tickets`:
   - заявка `4` сохранила статус `IN_PROGRESS`, мастера `technicianId: 1` и исходный `dueAt`;
   - демонстрационные заявки `1..3` не продублировались.

### 3. Примеры запросов с ошибками (`application/problem+json` + `code`)

- **400 Bad Request (`code: "INVALID_REQUEST"`)** — пустое обязательное поле:

```bash
curl -i -X POST http://localhost:8080/tickets \
  -H "Content-Type: application/json" \
  -d '{"deviceName": "   ", "issueDescription": "Broken screen"}'
```

- **400 Bad Request (`code: "INVALID_REQUEST"`)** — неизвестное значение `priority`:

```bash
curl -i -X POST http://localhost:8080/tickets \
  -H "Content-Type: application/json" \
  -d '{"deviceName": "iPhone 15", "issueDescription": "Screen", "priority": "CRITICAL"}'
```

- **404 Not Found (`code: "TICKET_NOT_FOUND"`)**:

```bash
curl -i http://localhost:8080/tickets/9999
```

- **404 Not Found (`code: "TECHNICIAN_NOT_FOUND"`)** (на заявке `id=1` в статусе `RECEIVED`):

```bash
curl -i -X PATCH http://localhost:8080/tickets/1/status \
  -H "Content-Type: application/json" \
  -d '{"status": "IN_PROGRESS", "technicianId": 9999}'
```

- **409 Conflict (`code: "INVALID_TRANSITION"`)** — недопустимый переход статуса:

```bash
curl -i -X PATCH http://localhost:8080/tickets/1/status \
  -H "Content-Type: application/json" \
  -d '{"status": "READY", "resolution": "Done"}'
```
