CREATE TABLE IF NOT EXISTS passports
(
    id       UUID         PRIMARY KEY,
    series           VARCHAR(10) NOT NULL,
    number           VARCHAR(10) NOT NULL,
    validity_date    TIMESTAMP    NOT NULL,
    department       VARCHAR(255) NOT NULL,
    issue_date       TIMESTAMP    NOT NULL
);
