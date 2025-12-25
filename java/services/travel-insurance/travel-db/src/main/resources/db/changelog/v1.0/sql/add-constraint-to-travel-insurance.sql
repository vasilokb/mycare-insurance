ALTER TABLE travel_service.travel_insurance ADD CONSTRAINT check_end_date CHECK (end_date > start_date);
ALTER TABLE travel_service.travel_insurance ADD CONSTRAINT check_start_date CHECK (start_date > creation_date);
