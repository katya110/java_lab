CREATE TABLE IF NOT EXISTS technicians (
    id BIGINT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    specialization VARCHAR(255) NOT NULL
);

CREATE SEQUENCE IF NOT EXISTS repair_ticket_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS repair_tickets (
    id BIGINT PRIMARY KEY DEFAULT nextval('repair_ticket_seq'),
    device_name VARCHAR(255) NOT NULL,
    issue_description TEXT NOT NULL,
    priority VARCHAR(16) NOT NULL CHECK (priority IN ('NORMAL', 'URGENT')),
    status VARCHAR(16) NOT NULL CHECK (status IN ('RECEIVED', 'IN_PROGRESS', 'READY', 'ISSUED')),
    received_at TIMESTAMPTZ NOT NULL,
    due_at TIMESTAMPTZ NOT NULL,
    technician_id BIGINT NULL REFERENCES technicians (id),
    resolution TEXT NULL
);

CREATE INDEX IF NOT EXISTS idx_repair_tickets_status_priority
    ON repair_tickets (status, priority);
