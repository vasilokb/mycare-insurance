CREATE TYPE EmploymentType_new AS ENUM ('FULL_TIME', 'PART_TIME');
CREATE TYPE ScheduleType_new AS ENUM ('FLEXIBLE', 'SHIFT', 'STANDARD');


ALTER TABLE vacancy ALTER COLUMN employ_type TYPE EmploymentType_new USING
    CASE
        WHEN employ_type = 'Полная занятость' THEN 'FULL_TIME'::EmploymentType_new
        WHEN employ_type = 'Частичная занятость' THEN 'PART_TIME'::EmploymentType_new
        END;

ALTER TABLE vacancy ALTER COLUMN schedule_work TYPE ScheduleType_new USING
    CASE
        WHEN schedule_work = 'Гибкий график' THEN 'FLEXIBLE'::ScheduleType_new
        WHEN schedule_work = 'Сменный график' THEN 'SHIFT'::ScheduleType_new
        END;

DROP TYPE EmploymentType;
DROP TYPE ScheduleType;

ALTER TYPE EmploymentType_new RENAME TO EmploymentType;
ALTER TYPE ScheduleType_new RENAME TO ScheduleType;

ALTER TABLE vacancy RENAME COLUMN employ_type TO employment_type;
ALTER TABLE vacancy RENAME COLUMN schedule_work TO schedule_type;