CREATE INDEX IF NOT EXISTS idx_offices_address_id
    ON offices(address_id);

CREATE INDEX IF NOT EXISTS idx_departments_office_id
    ON departments(office_id);

CREATE INDEX IF NOT EXISTS idx_employees_department
    ON employees(department);

CREATE INDEX IF NOT EXISTS idx_employees_manager_id
    ON employees(manager_id);

CREATE INDEX IF NOT EXISTS idx_employees_addresses_employee_id
    ON employees_addresses(employee_id);

CREATE INDEX IF NOT EXISTS idx_employees_addresses_address_id
    ON employees_addresses(address_id);

CREATE INDEX IF NOT EXISTS idx_employees_passports_employee_id
    ON employees_passports(employee_id);

CREATE INDEX IF NOT EXISTS idx_contact_numbers_employee_id
    ON contact_numbers(employee_id);

CREATE INDEX IF NOT EXISTS idx_fcm_tokens_employee_id
    ON fcm_tokens(employee_id);
