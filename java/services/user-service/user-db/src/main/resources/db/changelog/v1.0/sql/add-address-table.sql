CREATE TABLE IF NOT EXISTS addresses
(
    id   UUID         PRIMARY KEY,
    country   VARCHAR(50) NOT NULL,
    district  VARCHAR(255) NOT NULL,
    city      VARCHAR(50) NOT NULL,
    street    VARCHAR(100) NOT NULL,
    house     VARCHAR(20) NOT NULL,
    porch     VARCHAR(50) NOT NULL,
    apartment int NOT NULL
);
