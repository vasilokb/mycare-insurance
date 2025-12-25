CREATE TYPE VacancyStatus AS ENUM ('DRAFTED', 'PUBLISHED', 'CLOSED');
--TODO: replace with latin qualifiers?
CREATE TYPE EmploymentType AS ENUM ('Полная занятость', 'Частичная занятость');
CREATE TYPE ScheduleType AS ENUM ('Гибкий график', 'Сменный график');
CREATE TYPE FeedbackStatus AS ENUM ('NEW', 'PUBLISHED', 'BLOCKED');
CREATE TYPE BlockTimeout AS ENUM ('MONTH', 'YEAR', 'INDEFINITELY');
CREATE TYPE BlockOperationType AS ENUM ('BLOCK', 'UNBLOCK', 'AUTO_BLOCK');
CREATE TYPE NewsStatus AS ENUM ('DRAFTED', 'PUBLISHED', 'EDITED', 'DELETED');
CREATE TYPE FaqTagType AS ENUM ('AUTO', 'DMS', 'PROPERTY', 'TRAVEL', 'RISK');

CREATE TABLE IF NOT EXISTS city(
                                   city_id  UUID NOT NULL,
                                   name     VARCHAR(50) NOT NULL,
                                   country  VARCHAR(50) NOT NULL,
                                   region   VARCHAR(50),
                                   district VARCHAR(50),

                                   CONSTRAINT city_pkey PRIMARY KEY (city_id),
                                   CONSTRAINT country_city UNIQUE (country, name)
);

CREATE TABLE IF NOT EXISTS office
(
    office_id uuid      NOT NULL,
    office_name         VARCHAR(255) NOT NULL,
    city_id uuid        NOT NULL,
    street              VARCHAR(50) NOT NULL,
    house_number        VARCHAR(10) NOT NULL,
    build_number        VARCHAR(10),
    floor               VARCHAR(10),
    apartment_number    VARCHAR(10),
    geo_lat             VARCHAR(10) NOT NULL,
    geo_lon             VARCHAR(10) NOT NULL,
    country_code        VARCHAR(4) NOT NULL,
    phone_number        VARCHAR(10) NOT NULL,
    email               VARCHAR(50) NOT NULL,
    work_days           VARCHAR(20) NOT NULL,
    photo_url           VARCHAR(250),
    start_time_weekday  TIME NOT NULL,
    end_time_weekday    TIME NOT NULL,
    lunch_start_weekday TIME,
    lunch_end_weekday   TIME,
    start_time_weekend  TIME,
    end_time_weekend    TIME,
    lunch_start_weekend TIME,
    lunch_end_weekend   TIME,
    created_at          TIMESTAMP NOT NULL,
    updated_at          TIMESTAMP NOT NULL,

    CONSTRAINT office_pkey PRIMARY KEY (office_id),
    CONSTRAINT fk_office_city FOREIGN KEY (city_id)
        REFERENCES city (city_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT office_country_code_check CHECK (country_code::text = ANY (ARRAY['+375'::VARCHAR, '+7'::VARCHAR]::text[])),
    CONSTRAINT office_work_days_check CHECK (work_days::text = ANY (ARRAY['5/2'::VARCHAR, '6/1'::VARCHAR, '7/0'::VARCHAR]::text[]))
);

CREATE TABLE IF NOT EXISTS contact
(
    contact_id   uuid NOT NULL,
    first_name   VARCHAR(20) NOT NULL,
    last_name    VARCHAR(20) NOT NULL,
    email        VARCHAR(50) NOT NULL,
    phone_number VARCHAR(17) NOT NULL,
    telegram     VARCHAR(30) NOT NULL,

    CONSTRAINT contact_pkey PRIMARY KEY (contact_id)
);

CREATE TABLE IF NOT EXISTS vacancy
(
    vacancy_id        UUID NOT NULL,
    title             VARCHAR(50) NOT NULL,
    short_description VARCHAR(200) NOT NULL,
    salary            DECIMAL(13,2) NOT NULL,
    tasks text        NOT NULL,
    offers text       NOT NULL,
    requirements text NOT NULL,
    contact_id uuid   NOT NULL,
    publication_date  DATE NOT NULL,
    is_active         BOOLEAN NOT NULL DEFAULT true,
    status            VacancyStatus NOT NULL,
    created_at        TIMESTAMP NOT NULL,
    update_at         TIMESTAMP NOT NULL,
    education         VARCHAR(250) NOT NULL,
    experience        VARCHAR(250) NOT NULL,
    skills            VARCHAR(250) NOT NULL,
    employ_type       EmploymentType NOT NULL,
    schedule_work     ScheduleType NOT NULL,
    office_id uuid    NOT NULL,
    is_updated        BOOLEAN,

    CONSTRAINT vacancy_pkey PRIMARY KEY (vacancy_id),
    CONSTRAINT fk_vacancy_contact FOREIGN KEY (contact_id)
        REFERENCES contact (contact_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fk_vacancy_office FOREIGN KEY (office_id)
        REFERENCES office (office_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT vacancy_tasks_check CHECK (char_length(tasks) <= 1000),
    CONSTRAINT vacancy_offers_check CHECK (char_length(offers) <= 1000),
    CONSTRAINT vacancy_requirements_check CHECK (char_length(requirements) <= 1000)
);

CREATE TABLE IF NOT EXISTS moderator
(
    insurance_specialist_id UUID NOT NULL,
    user_id                 UUID NOT NULL,

    CONSTRAINT moderator_pkey PRIMARY KEY (insurance_specialist_id),
    CONSTRAINT moderator_user_id_key UNIQUE (user_id)
    -- wrong dependency?
--     CONSTRAINT fk_moderator_block FOREIGN KEY (insurance_specialist_id)
--     REFERENCES info_service.block (insurance_specialist_id) MATCH SIMPLE
--     ON UPDATE NO ACTION
--     ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS feedback
(
    feedback_id             UUID NOT NULL,
    user_id uuid            NOT NULL,
    short_name              VARCHAR(255),
    text                    TEXT NOT NULL,
    rating                  VARCHAR(1) NOT NULL,
    start_datetime          TIMESTAMP NOT NULL,
    insurance_specialist_id UUID,
    update_datetime         TIMESTAMP NOT NULL,
    ins_response            VARCHAR(255),
    status                  FeedbackStatus NOT NULL,

    CONSTRAINT feedback_pkey PRIMARY KEY (feedback_id),
    --wrong dependency?
--     CONSTRAINT fk_feedback_block FOREIGN KEY (feedback_id)
--     REFERENCES info_service.block (feedback_id) MATCH SIMPLE
--                               ON UPDATE NO ACTION
--                               ON DELETE NO ACTION,
    CONSTRAINT fk_moderator_feedback FOREIGN KEY (insurance_specialist_id)
        REFERENCES moderator (insurance_specialist_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT text_length CHECK (char_length(text) <= 500)
);

CREATE TABLE IF NOT EXISTS block
(
    block_id uuid           NOT NULL,
    user_id uuid            NOT NULL,
    operation               BlockOperationType NOT NULL,
    operation_datetime      TIMESTAMP NOT NULL,
    insurance_specialist_id UUID NOT NULL,
    block_reason            VARCHAR(255) NOT NULL,
    block_timeout           BlockTimeout,
    feedback_id uuid        NOT NULL,

    --correct dependencies?
    CONSTRAINT block_insurance_specialist_id_fkey FOREIGN KEY (insurance_specialist_id)
        REFERENCES moderator (insurance_specialist_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,

    CONSTRAINT block_feedback_id_fkey FOREIGN KEY (feedback_id)
        REFERENCES feedback (feedback_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    --/

    CONSTRAINT blocked_user_pkey PRIMARY KEY (block_id),
    CONSTRAINT unique_feedback_id UNIQUE (feedback_id),
    CONSTRAINT unique_insurance_specialist_id UNIQUE (insurance_specialist_id)
);

CREATE TABLE IF NOT EXISTS news
(
    news_id                 UUID NOT NULL,
    insurance_specialist_id UUID NOT NULL,
    publication_datetime    TIMESTAMP NOT NULL,
    title                   VARCHAR(100) NOT NULL,
    text                    TEXT NOT NULL,
    update_datetime         TIMESTAMP,
    status                  NewsStatus NOT NULL,
    file                    VARCHAR(200),

    CONSTRAINT news_pkey PRIMARY KEY (news_id),
    CONSTRAINT fk_moderator_news FOREIGN KEY (insurance_specialist_id)
        REFERENCES moderator (insurance_specialist_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT text_length CHECK (char_length(text) <= 1000)
);

CREATE TABLE IF NOT EXISTS faq
(
    faq_id     UUID NOT NULL,
    tag        FaqTagType NOT NULL,
    faq_number INTEGER NOT NULL,
    question   VARCHAR(100) NOT NULL,
    answer     VARCHAR(200) NOT NULL,

    CONSTRAINT faq_pkey PRIMARY KEY (faq_id)
);

CREATE TABLE IF NOT EXISTS info_document
(
    id uuid      NOT NULL,
    name VARCHAR(50) NOT NULL,
    document_url VARCHAR(100) NOT NULL,

    CONSTRAINT info_document_pkey PRIMARY KEY (id),
    CONSTRAINT info_document_name_key UNIQUE (name)
);