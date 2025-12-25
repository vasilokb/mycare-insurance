CREATE TRIGGER set_upload_date
    BEFORE INSERT
    ON travel_service.travel_claim_document
    FOR EACH ROW
EXECUTE FUNCTION set_default_upload_date();
