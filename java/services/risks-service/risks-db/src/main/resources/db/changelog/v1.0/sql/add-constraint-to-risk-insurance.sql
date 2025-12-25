ALTER TABLE risk_service.risk_insurance ADD CONSTRAINT check_end_date CHECK (end_date > start_date) NOT VALID;
ALTER TABLE risk_service.risk_insurance ADD CONSTRAINT check_start_date CHECK (start_date > creation_date) NOT VALID;
