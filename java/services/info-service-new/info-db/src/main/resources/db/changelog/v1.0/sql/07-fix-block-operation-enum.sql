-- Транзакция 1: Добавляем новое значение в ENUM
ALTER TYPE blockoperationtype ADD VALUE 'AUTO_UNBLOCK';

-- Транзакция 2: Обновляем данные
UPDATE block
SET operation = 'AUTO_UNBLOCK'::blockoperationtype
WHERE operation::text = 'AUTO_BLOCK';

-- Транзакция 3: Пересоздаем ENUM
BEGIN;
ALTER TYPE blockoperationtype RENAME TO old_blockoperationtype;
CREATE TYPE blockoperationtype AS ENUM ('BLOCK', 'UNBLOCK', 'AUTO_UNBLOCK');
ALTER TABLE block
    ALTER COLUMN operation TYPE blockoperationtype
        USING operation::text::blockoperationtype;
DROP TYPE old_blockoperationtype;
COMMIT;