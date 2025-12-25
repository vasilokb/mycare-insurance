DELETE FROM travel_claim_document WHERE travel_claim_id IN (SELECT travel_claim_id FROM travel_claim WHERE date_of_incident > CURRENT_DATE);
DELETE FROM travel_claim WHERE date_of_incident > CURRENT_DATE;
ALTER TABLE travel_claim ADD CONSTRAINT chk_date_of_incident CHECK (date_of_incident <= CURRENT_DATE);