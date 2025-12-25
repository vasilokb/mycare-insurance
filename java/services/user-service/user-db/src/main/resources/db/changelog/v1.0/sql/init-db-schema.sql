CREATE TYPE UserType AS ENUM ('INDIVIDUAL', 'COMPANY', 'EMPLOYEE');
CREATE TYPE UserRole AS ENUM ('USER', 'MODERATOR', 'ADMIN');
CREATE TYPE Gender AS ENUM ('MALE', 'FEMALE');

CREATE TABLE users
(
    user_id       UUID PRIMARY KEY,
    user_type     UserType     NOT NULL,
    user_role     UserRole     NOT NULL,
    login         VARCHAR(255) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    is_active     BOOLEAN      NOT NULL,
    create_date   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    address_reg   VARCHAR(255) NOT NULL,
    address_post  VARCHAR(255),
    email         VARCHAR(255),
    phone         VARCHAR(17)
);

CREATE TABLE individuals
(
    user_id                UUID PRIMARY KEY REFERENCES users (user_id),
    first_name             VARCHAR(40)  NOT NULL,
    last_name              VARCHAR(40)  NOT NULL,
    middle_name            VARCHAR(40),
    birth_date             DATE         NOT NULL,
    gender                 Gender       NOT NULL,
    passport_series        VARCHAR(4)   NOT NULL,
    passport_number        VARCHAR(7)   NOT NULL,
    passport_validity_date DATE         NOT NULL,
    passport_department    VARCHAR(255) NOT NULL

);

CREATE TABLE companies
(
    user_id        UUID PRIMARY KEY REFERENCES users (user_id),
    name           VARCHAR(255) NOT NULL,
    inn            VARCHAR(12)  NOT NULL,
    kpp            VARCHAR(9),
    signs_contract VARCHAR(255) NOT NULL,
    basis_act      VARCHAR(255) NOT NULL
);

CREATE TABLE employees
(
    user_id    UUID PRIMARY KEY REFERENCES individuals (user_id),
    department VARCHAR(40) NOT NULL,
    position   VARCHAR(40) NOT NULL
);

CREATE TABLE tokens
(
    token_id       UUID PRIMARY KEY,
    user_id        UUID REFERENCES users (user_id),
    jwt_token      VARCHAR(255) NOT NULL,
    access_token   VARCHAR(255) NOT NULL,
    refresh_token  VARCHAR(255) NOT NULL,
    creation_time  TIMESTAMP    NOT NULL,
    token_lifetime BIGINT       NOT NULL,
    is_active      BOOLEAN      NOT NULL DEFAULT FALSE
);
