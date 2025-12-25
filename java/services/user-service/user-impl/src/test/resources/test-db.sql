-- Часть 1: Создание таблиц без внешних ключей
CREATE TABLE IF NOT EXISTS passports
(
    id
    UUID
    PRIMARY
    KEY,
    series
    VARCHAR
(
    4
) NOT NULL,
    number VARCHAR
(
    8
) NOT NULL,
    validity_date DATE NOT NULL,
    department VARCHAR
(
    124
) NOT NULL,
    issue_date DATE NOT NULL
    );

CREATE TABLE IF NOT EXISTS addresses
(
    id
    UUID
    PRIMARY
    KEY,
    country
    VARCHAR
(
    50
) NOT NULL,
    district TEXT NOT NULL,
    city VARCHAR
(
    50
) NOT NULL,
    street VARCHAR
(
    100
) NOT NULL,
    house VARCHAR
(
    20
) NOT NULL,
    porch VARCHAR
(
    40
) NOT NULL,
    apartment TEXT NOT NULL
    );

CREATE TABLE IF NOT EXISTS users
(
    id
    UUID
    PRIMARY
    KEY,
    email
    VARCHAR
(
    255
),
    first_name VARCHAR
(
    40
) NOT NULL,
    last_name VARCHAR
(
    40
) NOT NULL,
    middle_name VARCHAR
(
    40
),
    birth_date DATE,
    gender VARCHAR
(
    20
),
    user_type VARCHAR
(
    20
) NOT NULL,
    create_date TIMESTAMP NOT NULL,
    update_time TIMESTAMP NOT NULL,
    phone VARCHAR
(
    17
),
    block_time TIMESTAMP,
    passport_id UUID,
    keycloak_id UUID,
    fcm_token TEXT
    );

CREATE TABLE IF NOT EXISTS documents
(
    id
    UUID
    PRIMARY
    KEY,
    document_name
    TEXT
    NOT
    NULL,
    document_type
    TEXT
    NOT
    NULL,
    user_id
    UUID
);

CREATE TABLE IF NOT EXISTS companies
(
    id
    UUID
    PRIMARY
    KEY,
    user_id
    UUID
    NOT
    NULL,
    name
    VARCHAR
(
    255
) NOT NULL,
    short_name VARCHAR
(
    255
),
    inn VARCHAR
(
    12
) NOT NULL,
    ogrn VARCHAR
(
    15
),
    kpp VARCHAR
(
    9
),
    bank VARCHAR
(
    255
),
    bill_number VARCHAR
(
    255
),
    address_id UUID,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
    );

CREATE TABLE IF NOT EXISTS individuals
(
    id
    UUID
    PRIMARY
    KEY,
    user_id
    UUID
    NOT
    NULL,
    address_reg_id
    UUID,
    address_post_id
    UUID
);

-- Измененная таблица employees - добавляем user_id для соответствия JPA-сущности
CREATE TABLE IF NOT EXISTS employees
(
    user_id
    UUID
    PRIMARY
    KEY, -- Изменено с id на user_id
    department
    VARCHAR
(
    40
) NOT NULL,
    position VARCHAR
(
    40
) NOT NULL
    );

-- Часть 2: Добавление внешних ключей
ALTER TABLE users
    ADD CONSTRAINT fk_users_passport
        FOREIGN KEY (passport_id) REFERENCES passports (id);

ALTER TABLE documents
    ADD CONSTRAINT fk_documents_user
        FOREIGN KEY (user_id) REFERENCES users (id);

ALTER TABLE companies
    ADD CONSTRAINT fk_companies_user
        FOREIGN KEY (user_id) REFERENCES users (id);
ALTER TABLE companies
    ADD CONSTRAINT fk_companies_address
        FOREIGN KEY (address_id) REFERENCES addresses (id);

ALTER TABLE individuals
    ADD CONSTRAINT fk_individuals_user
        FOREIGN KEY (user_id) REFERENCES users (id);
ALTER TABLE individuals
    ADD CONSTRAINT fk_individuals_address_reg
        FOREIGN KEY (address_reg_id) REFERENCES addresses (id);
ALTER TABLE individuals
    ADD CONSTRAINT fk_individuals_address_post
        FOREIGN KEY (address_post_id) REFERENCES addresses (id);

-- Измененный внешний ключ для employees
ALTER TABLE employees
    ADD CONSTRAINT fk_employees_user
        FOREIGN KEY (user_id) REFERENCES users (id);

-- Часть 3: Вставка данных (с отключенными FK)
SET
session_replication_role = replica;

-- Вставка тестовых данных в addresses
INSERT INTO addresses (id, country, district, city, street, house, porch, apartment)
VALUES ('560e8400-e29b-41d4-a716-446655440000', 'Россия', 'Центральный федеральный округ', 'Москва',
        'Ленина', '10', '1', '15'),
       ('660e8400-e29b-41d4-a716-446655440001', 'Россия', 'Северо-Западный федеральный округ',
        'Санкт-Петербург', 'Невский', '25', '2', '7'),
       ('660e8400-e29b-41d4-a716-446655440000', 'Россия', 'Северо-Западный федеральный округ',
        'Санкт-Петербург', 'Невский', '25', '2', '7');

-- Вставка тестовых данных в passports
INSERT INTO passports (id, series, number, validity_date, department, issue_date)
VALUES ('3fa85f64-5717-4562-b3fc-2c963f66afa6', '1235', '567891', '2030-01-01',
        'testDepartment', '1990-01-01');

-- Вставка тестовых данных в users
INSERT INTO users (id, email, first_name, last_name, middle_name, birth_date, gender, user_type,
                   create_date, update_time, phone, passport_id, keycloak_id)
VALUES ('110e8400-e29b-41d4-a716-446655440000', 'user@example.com', 'Пётр', 'Петров', 'Иванович',
        '1990-01-01', 'MALE', 'INDIVIDUAL', NOW(), NOW(), '+79991234567',
        '3fa85f64-5717-4562-b3fc-2c963f66afa6', '550e8400-e29b-41d4-a716-446655440000'),

       ('550e8400-e29b-41d4-a716-446655440000', 'company1@example.com', 'Компания1', 'ТехноПром',
        NULL, NULL, NULL, 'COMPANY', NOW(), NOW(), NULL, NULL,
        '550e8400-e29b-41d4-a716-446655440001'),

       ('550e8400-e29b-41d4-a716-446655440001', 'company2@example.com', 'Компания2',
        'Рога и Копыта',
        NULL, NULL, NULL, 'COMPANY', NOW(), NOW(), NULL, NULL,
        '550e8400-e29b-41d4-a716-446655440002');
-- Вставка тестовых данных в individuals
INSERT INTO individuals (id, user_id, address_reg_id, address_post_id)
VALUES ('110e8400-e29b-41d4-a716-446655440000', '110e8400-e29b-41d4-a716-446655440000',
        '660e8400-e29b-41d4-a716-446655440000', '660e8400-e29b-41d4-a716-446655440001');

-- Измененная вставка в employees - используем user_id вместо id
INSERT INTO employees (user_id, department, position)
VALUES ('110e8400-e29b-41d4-a716-446655440000', 'IT', 'Developer');

-- Вставка тестовых данных в companies
INSERT INTO companies (id, user_id, name, short_name, inn, ogrn, kpp, bank, bill_number, address_id,
                       created_at, updated_at)
VALUES ('550e8400-e29b-41d4-a716-446655440000', '550e8400-e29b-41d4-a716-446655440000',
        'ООО "ТехноПром"', 'ТехноПром', '123456789012', '123456789012345', '123456789', 'Сбербанк',
        '40702810123456789012', '660e8400-e29b-41d4-a716-446655440000', NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440001', '550e8400-e29b-41d4-a716-446655440001',
        'АО "Рога и Копыта"', 'РиК', '987654321098', '987654321098765', '987654321', 'Альфа-Банк',
        '40702810987654321098', '660e8400-e29b-41d4-a716-446655440001', NOW(), NOW());

-- Вставка тестовых данных в documents
INSERT INTO documents (id, document_name, document_type, user_id)
VALUES ('880e8400-e29b-41d4-a716-446655440000', 'Договор', 'CONTRACT',
        '110e8400-e29b-41d4-a716-446655440000'),
       ('880e8400-e29b-41d4-a716-446655440001', 'Счет', 'INVOICE',
        '110e8400-e29b-41d4-a716-446655440000');

-- Включаем проверку FK обратно
SET
session_replication_role = DEFAULT;