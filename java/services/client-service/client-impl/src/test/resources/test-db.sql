-- init-test-db.sql

-- Создание enum
CREATE TYPE ClientAddressType AS ENUM ('REGISTRATION', 'RESIDENCE');
CREATE TYPE ClientStatus AS ENUM ('ACTIVE','INACTIVE','BLOCKED','EXPIRED');
CREATE TYPE ClientType AS ENUM ('INDIVIDUAL','REPRESENTATIVE_ADMIN','REPRESENTATIVE');
CREATE TYPE Gender AS ENUM ('MALE','FEMALE');
CREATE TYPE OfficeType AS ENUM ('MAIN','SECONDARY');
CREATE TYPE DocumentStatus AS ENUM ('ACTIVE','INACTIVE', 'PENDING', 'EXPIRED');
CREATE TYPE Role AS ENUM ('REPRESENTATIVE','REPRESENTATIVE_ADMIN');

-- Таблица addresses
CREATE TABLE addresses
(
    id              UUID                    NOT NULL,
    country         VARCHAR(50)             NOT NULL,
    region          VARCHAR(50),
    district        VARCHAR(50),
    city            VARCHAR(50)             NOT NULL,
    street          VARCHAR(50)             NOT NULL,
    house_number    VARCHAR(20)             NOT NULL,
    building_number VARCHAR(20),
    porch_number    VARCHAR(20),
    flat_number     VARCHAR(20),
    room_number     VARCHAR(20),
    postal_code     VARCHAR(6),
    created_at      TIMESTAMP DEFAULT now() NOT NULL,
    updated_at      TIMESTAMP DEFAULT now() NOT NULL,
    CONSTRAINT pk_addresses PRIMARY KEY (id)
);

-- Таблица clients
CREATE TABLE clients
(
    id          UUID                            NOT NULL,
    keycloak_id UUID                            NOT NULL,
    email       VARCHAR(255)                    NOT NULL,
    phone       VARCHAR(17)                     NOT NULL,
    snils       VARCHAR(11)                     NOT NULL,
    client_type ClientType                      NOT NULL,
    first_name  VARCHAR(40)                     NOT NULL,
    last_name   VARCHAR(40)                     NOT NULL,
    middle_name VARCHAR(40),
    gender      Gender                          NOT NULL,
    birth_date  DATE                            NOT NULL,
    created_at  TIMESTAMP    DEFAULT now()      NOT NULL,
    updated_at  TIMESTAMP    DEFAULT now()      NOT NULL,
    status      ClientStatus DEFAULT 'INACTIVE' NOT NULL,
    CONSTRAINT pk_clients PRIMARY KEY (id)
);

-- Таблица clients_addresses
CREATE TABLE clients_addresses
(
    id         UUID              NOT NULL,
    client_id  UUID              NOT NULL,
    address_id UUID              NOT NULL,
    type       ClientAddressType NOT NULL,
    CONSTRAINT pk_client_address PRIMARY KEY (id)
);

-- Таблица clients_employees
CREATE TABLE clients_employees
(
    id                      UUID NOT NULL,
    client_id               UUID NOT NULL,
    insurance_specialist_ic UUID,
    claim_specialist_ic     UUID,
    vip_client_manager_ic   UUID,
    CONSTRAINT pk_client_employee PRIMARY KEY (id)
);

-- Таблица clients_passports
CREATE TABLE clients_passports
(
    id              UUID         NOT NULL,
    series          VARCHAR(4)   NOT NULL,
    number          VARCHAR(6)   NOT NULL,
    department_code VARCHAR(7)   NOT NULL,
    department      VARCHAR(255) NOT NULL,
    issue_date      DATE         NOT NULL,
    client_id       UUID         NOT NULL,
    CONSTRAINT pk_client_passport PRIMARY KEY (id)
);

-- Таблица clients_statuses_history
CREATE TABLE clients_statuses_history
(
    id         UUID                    NOT NULL,
    old_status ClientStatus,
    new_status ClientStatus            NOT NULL,
    changed_at TIMESTAMP DEFAULT now() NOT NULL,
    reason     TEXT,
    client_id  UUID                    NOT NULL,
    CONSTRAINT pk_client_status_history PRIMARY KEY (id)
);

-- Таблица companies
CREATE TABLE companies
(
    id         UUID                    NOT NULL,
    full_name  VARCHAR(255)            NOT NULL,
    short_name VARCHAR(255)            NOT NULL,
    inn        VARCHAR(12)             NOT NULL,
    ogrn       VARCHAR(15)             NOT NULL,
    ogrn_date  DATE                    NOT NULL,
    kpp        VARCHAR(9)              NOT NULL,
    created_at TIMESTAMP DEFAULT now() NOT NULL,
    updated_at TIMESTAMP DEFAULT now() NOT NULL,
    CONSTRAINT pk_companies PRIMARY KEY (id)
);

-- Таблица companies_addresses
CREATE TABLE companies_addresses
(
    id            UUID        NOT NULL,
    company_id    UUID        NOT NULL,
    address_id    UUID        NOT NULL,
    office_type   OfficeType  NOT NULL,
    office_number VARCHAR(50) NOT NULL,
    CONSTRAINT pk_company_address PRIMARY KEY (id)
);

-- Таблица documents
CREATE TABLE documents
(
    id         UUID                    NOT NULL,
    name       VARCHAR(255)            NOT NULL,
    number     VARCHAR(40)             NOT NULL,
    status     DocumentStatus          NOT NULL,
    mongo_id   VARCHAR(255)            NOT NULL,
    loaded_at  TIMESTAMP DEFAULT now() NOT NULL,
    expired_at TIMESTAMP,
    update_at  TIMESTAMP DEFAULT now(),
    client_id  UUID                    NOT NULL,
    registration_date TIMESTAMP,
    CONSTRAINT pk_documents PRIMARY KEY (id)
);

-- Таблица fcm_tokens
CREATE TABLE fcm_tokens
(
    id         UUID                    NOT NULL,
    token      VARCHAR(255)            NOT NULL,
    created_at TIMESTAMP DEFAULT now() NOT NULL,
    client_id  UUID                    NOT NULL,
    CONSTRAINT pk_fcm_token PRIMARY KEY (id)
);

-- Таблица representatives
CREATE TABLE representatives
(
    id                      UUID                    NOT NULL,
    client_id               UUID                    NOT NULL,
    company_id              UUID                    NOT NULL,
    role                    Role                    NOT NULL,
    job_title               VARCHAR(200)            NOT NULL,
    work_phone              VARCHAR(17)             NOT NULL,
    fax                     VARCHAR(17),
    created_at              TIMESTAMP DEFAULT now() NOT NULL,
    updated_at              TIMESTAMP DEFAULT now() NOT NULL,
    claim_specialist_cc     UUID,
    vip_client_manager_cc   UUID,
    insurance_specialist_cc UUID,
    CONSTRAINT pk_representative PRIMARY KEY (id)
);

-- Добавление уникальных ограничений
ALTER TABLE clients_passports
    ADD CONSTRAINT uc_client_passport_client UNIQUE (client_id);
ALTER TABLE clients
    ADD CONSTRAINT uc_client_email UNIQUE (email);
ALTER TABLE clients
    ADD CONSTRAINT uc_client_snils UNIQUE (snils);
ALTER TABLE clients
    ADD CONSTRAINT uc_client_keycloak_id UNIQUE (keycloak_id);
ALTER TABLE clients
    ADD CONSTRAINT uc_client_phone UNIQUE (phone);
ALTER TABLE fcm_tokens
    ADD CONSTRAINT uc_fcm_token_token UNIQUE (token);
ALTER TABLE representatives
    ADD CONSTRAINT uc_representative_client UNIQUE (client_id);
ALTER TABLE representatives
    ADD CONSTRAINT uc_representative_company UNIQUE (company_id);
ALTER TABLE companies
    ADD CONSTRAINT uc_company_inn UNIQUE (inn);
ALTER TABLE companies
    ADD CONSTRAINT uc_company_ogrn UNIQUE (ogrn);

-- Добавление внешних ключей
ALTER TABLE clients_addresses
    ADD CONSTRAINT FK_CLIENT_ADDRESS_ON_ADDRESS FOREIGN KEY (address_id) REFERENCES addresses (id);
ALTER TABLE clients_addresses
    ADD CONSTRAINT FK_CLIENT_ADDRESS_ON_CLIENT FOREIGN KEY (client_id) REFERENCES clients (id);
ALTER TABLE clients_employees
    ADD CONSTRAINT FK_CLIENT_EMPLOYEE_ON_CLIENT FOREIGN KEY (client_id) REFERENCES clients (id);
ALTER TABLE clients_passports
    ADD CONSTRAINT FK_CLIENT_PASSPORT_ON_CLIENT FOREIGN KEY (client_id) REFERENCES clients (id);
ALTER TABLE clients_statuses_history
    ADD CONSTRAINT FK_CLIENT_STATUS_HISTORY_ON_CLIENT FOREIGN KEY (client_id) REFERENCES clients (id);
ALTER TABLE companies_addresses
    ADD CONSTRAINT FK_COMPANY_ADDRESS_ON_ADDRESS FOREIGN KEY (address_id) REFERENCES addresses (id);
ALTER TABLE companies_addresses
    ADD CONSTRAINT FK_COMPANY_ADDRESS_ON_COMPANY FOREIGN KEY (company_id) REFERENCES companies (id);
ALTER TABLE documents
    ADD CONSTRAINT FK_DOCUMENTS_ON_CLIENT FOREIGN KEY (client_id) REFERENCES clients (id);
ALTER TABLE fcm_tokens
    ADD CONSTRAINT FK_FCM_TOKEN_ON_CLIENT FOREIGN KEY (client_id) REFERENCES clients (id);
ALTER TABLE representatives
    ADD CONSTRAINT FK_REPRESENTATIVE_ON_CLIENT FOREIGN KEY (client_id) REFERENCES clients (id);
ALTER TABLE representatives
    ADD CONSTRAINT FK_REPRESENTATIVE_ON_COMPANY FOREIGN KEY (company_id) REFERENCES companies (id);

INSERT INTO addresses (id, country, city, street, house_number, created_at, updated_at)
VALUES ('b0eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 'Russia', 'Moscow', 'Tverskaya', '10', NOW(),
        NOW()),
       ('22222222-2222-2222-2222-222222222222', 'Russia', 'Saint Petersburg', 'Nevsky Prospect',
        '25', NOW(), NOW());

INSERT INTO clients (id, keycloak_id, email, phone, snils, client_type, first_name, last_name,
                     gender, birth_date, created_at, updated_at, status)
VALUES ('660e8400-e29b-41d4-a716-446655440001', '44444444-4444-4444-4444-444444444444',
        'test@example.com', '+79161234567', '12345678901', 'INDIVIDUAL', 'Ivan', 'Ivanov', 'MALE',
        '1990-01-01', NOW(), NOW(), 'ACTIVE');

INSERT INTO companies (id, full_name, short_name, inn, ogrn, ogrn_date, kpp, created_at, updated_at)
VALUES ('660e8400-e29b-41d4-a716-446655440000', 'Публичное акционерное общество «Пример»',
        'ПАО «Пример»', '123456789012', '123456789012345', '2020-01-15', '123456789',
        CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP);

INSERT INTO companies_addresses (id, company_id, address_id, office_type, office_number)
VALUES (gen_random_uuid(), '660e8400-e29b-41d4-a716-446655440000',
        'b0eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 'MAIN', '101');

INSERT INTO clients_passports (id, series, number, department_code, department, issue_date,
                               client_id)
VALUES ('660e8400-e29b-41d4-a716-446655440002', '4510', '123456', '770-001',
        'Отделом УФМС России по г. Москве',
        '2020-05-15', '660e8400-e29b-41d4-a716-446655440001');

INSERT INTO clients_addresses (id, client_id, address_id, type)
VALUES (gen_random_uuid(), '660e8400-e29b-41d4-a716-446655440001',
        '22222222-2222-2222-2222-222222222222', 'REGISTRATION');

INSERT INTO clients_addresses (id, client_id, address_id, type)
VALUES (gen_random_uuid(), '660e8400-e29b-41d4-a716-446655440001',
        'b0eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 'RESIDENCE');