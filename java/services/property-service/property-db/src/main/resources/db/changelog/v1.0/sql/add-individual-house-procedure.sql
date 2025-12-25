CREATE OR REPLACE PROCEDURE property_service.individual_house_application(
    _country VARCHAR,
    _region VARCHAR,
    _district VARCHAR,
    _city VARCHAR,
    _street VARCHAR,
    _house_number VARCHAR,
    _build_number VARCHAR,
    _house_type VARCHAR,
    _year_build_house INT,
    _geography VARCHAR,
    _program VARCHAR,
    _cost NUMERIC,
    _individual_id VARCHAR,
    _start_date DATE,
    _end_date DATE,
    _sum_insured NUMERIC,
    _payment_sum NUMERIC
)
    LANGUAGE plpgsql
AS
$$
BEGIN
    -- Вставка данных в таблицу address и возврат address_id
    WITH home_address AS (
        INSERT INTO property_service.address (country, region, district, city, street, house_number, build_number)
            VALUES (_country, _region, _district, _city, _street, _house_number, _build_number) RETURNING address_id
    ),
         -- Вставка данных в таблицу house_property и возврат house_property_id
         houseproperty AS (
             INSERT INTO property_service.house_property (house_type, year_build_house, geography, program)
                 VALUES (_house_type::property_service.housetype, _year_build_house,
                         _geography::property_service.geography,
                         _program::property_service.program) RETURNING house_property_id
         )
         -- Вставка данных в таблицу property_insurance
    INSERT
    INTO property_service.property_insurance (address_id, cost, creation_date, individual_id, start_date, end_date,
                                              insurance_status,
                                              sum_insured, payment_frequency, payment_sum, property_type_id,
                                              property_id)
    VALUES ((SELECT address_id FROM home_address),
            _cost, NOW(), _individual_id::uuid, _start_date, _end_date, 'PENDING'::property_service.insurancestatus,
            _sum_insured, 'ONCE_IN_TWELVE_MONTHS'::property_service.paymentfrequency, _payment_sum,
            (SELECT property_type_id
             FROM property_service.property_type
             WHERE property_type_description = 'HOUSE_PROPERTY'),
            (SELECT house_property_id FROM houseproperty));
END;
$$;