CREATE TABLE IF NOT EXISTS documents
(
    id   UUID         PRIMARY KEY,
    document_type VARCHAR(255) NOT NULL,
    document_name VARCHAR(255) NOT NULL,
    user_id       UUID REFERENCES users (id)
);
