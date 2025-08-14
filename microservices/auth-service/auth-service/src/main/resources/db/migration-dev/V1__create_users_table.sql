CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    enabled BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT now()
);

INSERT INTO users (id, name, email, password)
VALUES (gen_random_uuid(), 'Mock User', 'dev@example.com', '$2a$10$uiPOBLk1hjvmavEapHtzZ.v1vdw0LlmVbTVXm.w5A1BGP0ShmW9ZK');