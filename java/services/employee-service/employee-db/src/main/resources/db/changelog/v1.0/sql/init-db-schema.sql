CREATE TYPE userrole AS ENUM(
    'INSURANCE_SPECIALIST_IC',
    'INSURANCE_SPECIALIST_CC',
    'INSURANCE_MODERATOR',
    'OPERATIONS_MANAGER',
    'CREDIT_MANAGER',
    'VIP_CLIENT_MANAGER',
    'SECURITY_AML_MANAGER',
    'BANK_ADMINISTRATOR',
    'IT_ADMINISTRATOR');
CREATE TYPE gender AS ENUM('MALE', 'FEMALE');

CREATE TABLE IF NOT EXISTS offices
(
   id      UUID PRIMARY KEY,
   city    varchar(255) NOT NULL,
   address varchar(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS departments
(
   id        UUID PRIMARY KEY,
   name      varchar(255) NOT NULL,
   phone     varchar(17),
   email     varchar(255) NOT NULL UNIQUE,
   office_id UUID         NOT NULL,
   CONSTRAINT fk_departments_office_id FOREIGN KEY (office_id) REFERENCES offices(id)
);

CREATE TABLE IF NOT EXISTS positions
(
   id            UUID PRIMARY KEY,
   title         varchar(255) NOT NULL,
   department_id UUID         NOT NULL,
   CONSTRAINT fk_positions_department_id FOREIGN KEY (department_id) REFERENCES departments(id)
);

CREATE TABLE IF NOT EXISTS employees
(
   id          UUID PRIMARY KEY,
   user_role   userrole     NOT NULL,
   created_at  timestamp with time zone NOT NULL DEFAULT CURRENT_TIMESTAMP,
   updated_at  timestamp with time zone NOT NULL DEFAULT CURRENT_TIMESTAMP,
   email       varchar(255) NOT NULL UNIQUE,
   phone       varchar(17),
   first_name  varchar(40)  NOT NULL,
   last_name   varchar(40)  NOT NULL,
   middle_name varchar(40),
   gender      gender       NOT NULL,
   birth_date  date         NOT NULL,
   block_date  date,
   keycloak_id uuid         NOT NULL UNIQUE,
   fcm_token   varchar(255),
   position    UUID         NOT NULL,
   office      UUID         NOT NULL,
   department  UUID         NOT NULL,
   is_active   boolean      NOT NULL,
     CONSTRAINT fk_employees_position_id    FOREIGN KEY (position)   REFERENCES positions(id),
     CONSTRAINT fk_employees_office_id      FOREIGN KEY (office)     REFERENCES offices(id),
     CONSTRAINT fk_employees_department_id  FOREIGN KEY (department) REFERENCES departments(id),
     CONSTRAINT chk_birth_before_created_at CHECK (birth_date < created_at)
);

CREATE TABLE IF NOT EXISTS clients_employee
(
   client_id UUID PRIMARY KEY,
   employee_id UUID NOT NULL,
     CONSTRAINT fk_clients_employee_employee_id FOREIGN KEY (employee_id) REFERENCES employees(id)
);
