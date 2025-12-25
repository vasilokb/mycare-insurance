CREATE OR REPLACE FUNCTION set_default_upload_date()
    RETURNS TRIGGER AS
$$
BEGIN
    IF NEW.upload_date IS NULL THEN
        NEW.upload_date := CURRENT_TIMESTAMP;
    END IF;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
