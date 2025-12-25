CREATE OR REPLACE FUNCTION property_service.generate_agreement_number(program_type INT)
    RETURNS VARCHAR
    LANGUAGE plpgsql
AS
$$
DECLARE
    current_year               TEXT;
    current_month              TEXT;
    next_sequence_number       TEXT;
    generated_agreement_number VARCHAR(13);
BEGIN
    current_year := to_char(current_date, 'YY');
    current_month := to_char(current_date, 'MM');

    IF to_char(current_date, 'YYYY-MM') <> (SELECT MAX(to_char(ap.date, 'YYYY-MM'))
                                            FROM property_service.agreement ap) THEN
        PERFORM setval('property_service.agreement_number_sequence', 1, false);
    END IF;
    next_sequence_number := LPAD(nextval('property_service.agreement_number_sequence')::text, 4, '0');
    generated_agreement_number := 'PRP-' || program_type || current_year || current_month || next_sequence_number;
    RETURN generated_agreement_number;
END;
$$;