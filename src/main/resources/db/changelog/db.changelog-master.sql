--liquibase formatted sql

--changeset dev:1
CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    age INTEGER,
    email TEXT,
    city TEXT,
    created_at TEXT NOT NULL
);

--rollback DROP TABLE IF EXISTS users;
