CREATE TABLE IF NOT EXISTS aircraft
(
    aircraft_id          UUID PRIMARY KEY,
    operator_name        VARCHAR(255) NOT NULL,
    registration_number  CHAR(8)   NOT NULL,
    certificate_number   CHAR(5)   NOT NULL,
    certificate_validity DATE         NOT NULL
);

CREATE TABLE IF NOT EXISTS people_on_board
(
    people_on_board_id UUID PRIMARY KEY,
    crew_count         INT            NOT NULL,
    amount_one_crew    NUMERIC(19, 2) NOT NULL,
    passengers_count   INT            NOT NULL,
    amount_one_pass    NUMERIC(19, 2) NOT NULL,
    personal_items     BOOLEAN,
    medical_expenses   BOOLEAN
);

CREATE TABLE IF NOT EXISTS aviation_program
(
    aviation_program_id    UUID PRIMARY KEY,
    aircraft_type          VARCHAR(255)   NOT NULL,
    flight_purpose         VARCHAR(255)   NOT NULL,
    amount_civil_liability NUMERIC(19, 2) NOT NULL,
    pilot_qualification    BOOLEAN        NOT NULL,
    aircraft_id            UUID,
    people_on_board_id     UUID,
    CONSTRAINT fk_program_aircraft FOREIGN KEY (aircraft_id) REFERENCES aircraft (aircraft_id),
    CONSTRAINT fk_program_people FOREIGN KEY (people_on_board_id) REFERENCES people_on_board (people_on_board_id)
);

CREATE TABLE IF NOT EXISTS aviation_claim
(
    aviation_claim_id     UUID PRIMARY KEY,
    claim_amount          NUMERIC(19, 2) NOT NULL,
    description_of_damage TEXT           NOT NULL,
    date_of_incident      DATE           NOT NULL,
    date_of_claim         TIMESTAMP      NOT NULL,
    claim_status          VARCHAR(255)   NOT NULL,
    reason_for_rejection  TEXT
);

CREATE TABLE IF NOT EXISTS aviation_claim_document
(
    aviation_claim_document_id UUID PRIMARY KEY,
    aviation_claim_id          UUID         NOT NULL,
    document_type              VARCHAR(255) NOT NULL,
    document_url               TEXT         NOT NULL,
    upload_date                TIMESTAMP    NOT NULL,
    document_name              TEXT         NOT NULL,
    CONSTRAINT fk_document_claim FOREIGN KEY (aviation_claim_id) REFERENCES aviation_claim (aviation_claim_id)
);