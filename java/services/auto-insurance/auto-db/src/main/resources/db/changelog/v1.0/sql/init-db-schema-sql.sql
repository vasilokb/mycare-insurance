CREATE TYPE Category AS ENUM ('CAR', 'CARGO', 'BUS', 'TRAILER', 'MOTORBIKE');
CREATE TYPE ClaimStatus AS ENUM ('PENDING', 'APPROVED', 'CANCELLED', 'REJECTED');
CREATE TYPE DocumentType AS ENUM ('PHOTOGRAPH', 'INSPECTION_REPORT', 'OTHER');
CREATE TYPE InsuranceStatus AS ENUM ('PENDING', 'APPROVED', 'CANCELLED', 'REJECTED');
CREATE TYPE InsuranceType AS ENUM ('OSAGO', 'CASCO', 'GREEN', 'BLUE');
CREATE TYPE PaymentFrequency AS ENUM ('ONCE_IN_MONTH', 'ONCE_IN_THREE_MONTHS', 'ONCE_IN_SIX_MONTHS','ONCE_IN_TWELVE_MONTHS');
CREATE TYPE PaymentStatus AS ENUM ('PAID', 'PENDING', 'FAILED');

CREATE TABLE auto
(
    auto_id         UUID PRIMARY KEY,
    auto_reg_number VARCHAR(20) NOT NULL,
    registered      BOOLEAN     NOT NULL,
    registered_city VARCHAR(50) NOT NULL,
    pts             VARCHAR(10) NOT NULL,
    vin             VARCHAR(17) NOT NULL,
    category        Category    NOT NULL,
    brand           VARCHAR(20) NOT NULL,
    model           VARCHAR(50) NOT NULL,
    year            INTEGER     NOT NULL,
    modification    VARCHAR(50) NOT NULL,
    power           INTEGER     NOT NULL
);

CREATE TABLE auto_program
(
    auto_program_id  UUID PRIMARY KEY,
    traffic_accident BOOLEAN NOT NULL,
    auto_theft       BOOLEAN NOT NULL,
    vandalism        BOOLEAN NOT NULL,
    fire             BOOLEAN NOT NULL,
    disaster         BOOLEAN NOT NULL,
    falling_objects  BOOLEAN NOT NULL,
    animal_collision BOOLEAN NOT NULL
);

CREATE TABLE auto_insurance
(
    auto_insurance_id UUID PRIMARY KEY,
    individual_id     UUID             NOT NULL,
    auto_program_id   UUID,
    creation_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    insurance_status  InsuranceStatus  NOT NULL,
    rejection_report  TEXT,
    is_deleted        BOOLEAN DEFAULT FALSE,
    sum_insured       DECIMAL(13, 2)   NOT NULL,
    cost              DECIMAL(13, 2)   NOT NULL,
    insurance_type    InsuranceType    NOT NULL,
    auto_id           UUID,
    start_date        DATE             NOT NULL CHECK (start_date < end_date),
    end_date          DATE             NOT NULL CHECK (end_date > start_date),
    payment_frequency PaymentFrequency NOT NULL,
    payment_sum       DECIMAL(13, 2)   NOT NULL,
    CONSTRAINT fk_auto_insurance_auto_program FOREIGN KEY (auto_program_id) REFERENCES auto_program (auto_program_id),
    CONSTRAINT fk_auto_insurance_auto_id FOREIGN KEY (auto_id) REFERENCES auto (auto_id)
);

CREATE TABLE auto_agreement
(
    auto_agreement_id UUID PRIMARY KEY,
    auto_insurance_id UUID,
    is_active         BOOLEAN       NOT NULL,
    payment_status    PaymentStatus NOT NULL,
    agreement_number  VARCHAR(13)   NOT NULL,
    date              DATE          NOT NULL,
        CONSTRAINT fk_auto_agreement_auto_insurance FOREIGN KEY (auto_insurance_id) REFERENCES auto_insurance (auto_insurance_id)
);

CREATE TABLE auto_insurance_claim
(
    claim_id              UUID PRIMARY KEY,
    auto_agreement_id     UUID,
    claim_amount          DECIMAL(13, 2) NOT NULL,
    description_of_damage TEXT           NOT NULL,
    data_of_accident      DATE           NOT NULL,
    data_of_claim         TIMESTAMP      NOT NULL DEFAULT NOW(),
    claim_status          ClaimStatus    NOT NULL,
    reason_for_rejection  TEXT,
    CONSTRAINT fk_auto_insurance_claim_auto_agreement FOREIGN KEY (auto_agreement_id) REFERENCES auto_agreement (auto_agreement_id)
);

CREATE TABLE auto_claim_document
(
    document_id   UUID PRIMARY KEY,
    claim_id      UUID,
    document_type DocumentType NOT NULL,
    document_name VARCHAR(255) NOT NULL,
    document_url  VARCHAR(255) NOT NULL,
    upload_date   TIMESTAMP    NOT NULL DEFAULT NOW(),
    CONSTRAINT fk_auto_claim_document_auto_insurance_claim FOREIGN KEY (claim_id) REFERENCES auto_insurance_claim (claim_id)
);