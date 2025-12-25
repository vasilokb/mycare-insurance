CREATE TYPE status AS ENUM ('ACTIVE', 'INACTIVE');

CREATE TYPE operatingMode AS ENUM ('OFFICE_WORK', 'WORK_IS_REMOTE', 'HYBRID');

CREATE TYPE numberType AS ENUM ('PERSONAL_PHONE', 'WORKER_PHONE', 'EMERGENCY_PHONE');

CREATE TYPE component AS ENUM ('BANK', 'INSURANCE', 'ADMIN');

CREATE TYPE addressesType AS ENUM ('REGISTRATION', 'RESIDENCE');

CREATE TABLE IF NOT EXISTS addresses
(
    id              UUID                    NOT NULL PRIMARY KEY,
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
    postal_code     VARCHAR(20),
    created_at      TIMESTAMP DEFAULT NOW() NOT NULL,
    updated_at      TIMESTAMP DEFAULT NOW() NOT NULL
);

CREATE TABLE IF NOT EXISTS offices
(
    id            UUID      DEFAULT gen_random_UUID() NOT NULL PRIMARY KEY,
    office_number VARCHAR(10)                         NOT NULL,
    address_id    UUID                                NOT NULL CONSTRAINT offices_addresses_id_fk REFERENCES addresses,
    created_at    TIMESTAMP DEFAULT now()             NOT NULL,
    updated_at    TIMESTAMP DEFAULT now()             NOT NULL
);

CREATE TABLE IF NOT EXISTS departments
(
    id         UUID      DEFAULT gen_random_UUID() NOT NULL PRIMARY KEY,
    name       VARCHAR(255)                        NOT NULL,
    phone      VARCHAR(20),
    email      VARCHAR(255)                        UNIQUE,
    office_id  UUID                                NOT NULL CONSTRAINT fk_departments_office_id REFERENCES offices,
    created_at TIMESTAMP DEFAULT now()             NOT NULL,
    updated_at TIMESTAMP DEFAULT now()             NOT NULL
);

CREATE TABLE IF NOT EXISTS employees
(
    id             UUID      DEFAULT gen_random_UUID()  NOT NULL PRIMARY KEY,
    employee_roles employeerole                         NOT NULL,
    created_at     TIMESTAMP DEFAULT now()              NOT NULL,
    updated_at     TIMESTAMP DEFAULT now()              NOT NULL,
    manager_id     UUID CONSTRAINT employees_employees_id_fk REFERENCES employees,
    email          VARCHAR(255)                         NOT NULL,
    first_name     VARCHAR(40)                          NOT NULL,
    last_name      VARCHAR(40)                          NOT NULL,
    middle_name    VARCHAR(40),
    gender         gender                               NOT NULL,
    birth_date     date                                 NOT NULL CONSTRAINT "birth_date-check" CHECK (birth_date > '1900-01-01'::date),
    keycloak_id    UUID                                 NOT NULL,
    component      component                            NOT NULL,
    position       VARCHAR(200)                         NOT NULL,
    department     UUID CONSTRAINT employees_departments_id_fk REFERENCES departments,
    status         status    DEFAULT 'INACTIVE'::status NOT NULL,
    operating_mode operatingmode                        NOT NULL
);

CREATE UNIQUE INDEX IF NOT EXISTS employees_email_uindex ON employees (email);

CREATE UNIQUE INDEX IF NOT EXISTS employees_keycloak_id_uindex ON employees (keycloak_id);

CREATE TABLE IF NOT EXISTS employees_addresses
(
    id          UUID        NOT NULL CONSTRAINT employees_addresses_pk PRIMARY KEY,
    employee_id UUID        NOT NULL CONSTRAINT employees_addresses_employees_id_fk REFERENCES employees,
    address_id  UUID        NOT NULL CONSTRAINT employees_addresses_addresses_id_fk REFERENCES addresses,
    type        addressesType NOT NULL
);

CREATE TABLE IF NOT EXISTS employees_passports
(
    id               UUID           NOT NULL CONSTRAINT employees_passports_pk PRIMARY KEY,
    employee_id      UUID           NOT NULL CONSTRAINT employees_passports_employees_id_fk REFERENCES employees,
    series           VARCHAR(4)     NOT NULL,
    number           VARCHAR(6)     NOT NULL,
    department_code  VARCHAR(7)     NOT NULL,
    department       VARCHAR(255)   NOT NULL,
    issue_date       DATE           NOT NULL
);

CREATE TABLE IF NOT EXISTS fcm_tokens
(
    id          UUID                    NOT NULL CONSTRAINT fcm_tokens_pk PRIMARY KEY,
    employee_id UUID                    NOT NULL CONSTRAINT fcm_tokens_employees_id_fk REFERENCES employees,
    token       VARCHAR(255)            NOT NULL,
    created_at  TIMESTAMP DEFAULT now() NOT NULL,
    CONSTRAINT fcm_tokens_pk_2 UNIQUE (employee_id, token)
);

CREATE TABLE IF NOT EXISTS contact_numbers
(
    id          UUID    DEFAULT gen_random_UUID() NOT NULL CONSTRAINT contact_numbers_pk PRIMARY KEY,
    employee_id UUID                              NOT NULL CONSTRAINT contact_numbers_employees_id_fk REFERENCES employees,
    number_type numbertype                        NOT NULL,
    number      VARCHAR(20)                       NOT NULL,
    is_primary  BOOLEAN DEFAULT false
);