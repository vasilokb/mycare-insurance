CREATE SEQUENCE auto_service.agreement_number_sequence
    START WITH 1
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9999
    NO CYCLE;

CREATE OR REPLACE FUNCTION auto_service.generate_agreement_number(insurance_type INT)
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

    IF to_char(current_date, 'YYYY-MM') <> (SELECT MAX(to_char(date, 'YYYY-MM'))
                                            FROM auto_service.auto_agreement) THEN
        PERFORM setval('auto_service.agreement_number_sequence', 1, false);
    END IF;
    next_sequence_number := LPAD(nextval('auto_service.agreement_number_sequence')::text, 4, '0');
    generated_agreement_number := 'AUT-' || insurance_type || current_year || current_month || next_sequence_number;
    RETURN generated_agreement_number;
END;
$$;
