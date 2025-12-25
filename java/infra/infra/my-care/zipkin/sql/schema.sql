CREATE DATABASE IF NOT EXISTS zipkin CHARACTER SET utf8 COLLATE utf8_general_ci;

USE zipkin;

-- Основная таблица для хранения спанов
CREATE TABLE IF NOT EXISTS zipkin_spans (
                                            `trace_id_high` BIGINT NOT NULL DEFAULT 0 COMMENT 'Если не используется, установите 0',
                                            `trace_id` BIGINT NOT NULL,
                                            `id` BIGINT NOT NULL,
                                            `name` VARCHAR(255) NOT NULL,
    `parent_id` BIGINT,
    `debug` BIT(1),
    `start_ts` BIGINT COMMENT 'Временная метка начала (микросекунды)',
    `duration` BIGINT COMMENT 'Продолжительность (микросекунды)',
    `remote_service_name` VARCHAR(255),
    PRIMARY KEY (`trace_id_high`, `trace_id`, `id`),
    INDEX (`name`),
    INDEX (`remote_service_name`),
    INDEX (`start_ts`)
    ) ENGINE=InnoDB ROW_FORMAT=COMPRESSED;

-- Таблица аннотаций
CREATE TABLE IF NOT EXISTS zipkin_annotations (
                                                  `trace_id_high` BIGINT NOT NULL DEFAULT 0 COMMENT 'Если не используется, установите 0',
                                                  `trace_id` BIGINT NOT NULL COMMENT 'Совпадает с zipkin_spans.trace_id',
                                                  `span_id` BIGINT NOT NULL COMMENT 'Совпадает с zipkin_spans.id',
                                                  `a_key` VARCHAR(255) NOT NULL COMMENT 'BinaryAnnotation.key или Annotation.value',
    `a_value` BLOB COMMENT 'BinaryAnnotation.value()',
    `a_type` INT NOT NULL COMMENT 'BinaryAnnotation.type() или -1 для Annotation',
    `a_timestamp` BIGINT COMMENT 'Микросекунды с эпохи Unix',
    `endpoint_ipv4` INT,
    `endpoint_ipv6` BINARY(16),
    `endpoint_port` SMALLINT,
    `endpoint_service_name` VARCHAR(255),
    FOREIGN KEY (`trace_id_high`, `trace_id`, `span_id`) REFERENCES zipkin_spans(`trace_id_high`, `trace_id`, `id`) ON DELETE CASCADE,
    UNIQUE KEY (`trace_id_high`, `trace_id`, `span_id`, `a_key`, `a_timestamp`)
    ) ENGINE=InnoDB ROW_FORMAT=COMPRESSED;

-- Таблица зависимостей между сервисами
CREATE TABLE IF NOT EXISTS zipkin_dependencies (
                                                   `day` DATE NOT NULL,
                                                   `parent` VARCHAR(255) NOT NULL,
    `child` VARCHAR(255) NOT NULL,
    `call_count` BIGINT,
    `error_count` BIGINT,
    PRIMARY KEY (`day`, `parent`, `child`)
    ) ENGINE=InnoDB ROW_FORMAT=COMPRESSED;

-- Дополнительные индексы для ускорения запросов
ALTER TABLE zipkin_spans ADD INDEX (`trace_id`);
ALTER TABLE zipkin_annotations ADD INDEX (`trace_id`, `span_id`);
ALTER TABLE zipkin_annotations ADD INDEX (`endpoint_service_name`);
ALTER TABLE zipkin_annotations ADD INDEX (`a_type`);
ALTER TABLE zipkin_annotations ADD INDEX (`a_key`);

-- Пользователь и права (настройте под свои нужды)
CREATE USER IF NOT EXISTS 'zipkin'@'%' IDENTIFIED WITH mysql_native_password BY 'zipkin';
GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, INDEX ON zipkin.* TO 'zipkin'@'%';
FLUSH PRIVILEGES;
