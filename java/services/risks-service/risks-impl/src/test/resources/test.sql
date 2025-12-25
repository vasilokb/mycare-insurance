DELETE
FROM cargo;
DELETE
FROM claim_document;
DELETE
FROM construction_installation;
DELETE
FROM risk_agreement;
DELETE
FROM risk_insurance;
DELETE
FROM risk_insurance_claim;

INSERT INTO risk_insurance(risk_insurance_id, company_id, cost, creation_date, is_deleted,
                           start_date, end_date, insurance_status, sum_insured, payment_frequency,
                           payment_sum, program_type)
VALUES ('700acc4a-e813-4c6e-9435-ae0ac60b8a97', 'e94b4759-29ec-4d8f-89b7-fcf39d53e598', 123.00,
        '2025-06-02 09:55:03.532229', false, '2025-06-03', '2025-06-11', 'APPROVED', 123.00,
        'ONCE_IN_MONTH', 123.00, 'CONSTR');

INSERT INTO construction_installation(construction_id, risk_insurance_id, construction_type,
                                      construction_square, construction_cost, construction_region,
                                      risk_type_construction)
VALUES ('02a38b70-5768-4bff-8bab-2e810269cf67', '700acc4a-e813-4c6e-9435-ae0ac60b8a97',
        'RESIDENTIAL_BUILDINGS', 123.00, 123.00, 'CITY', 'BASIC');

INSERT INTO risk_agreement(risk_agreement_id, risk_insurance_id, date, is_active, payment_status,
                           agreement_number)
VALUES ('a35893b1-08c6-451c-bdc3-6e3ba62b06a6', '700acc4a-e813-4c6e-9435-ae0ac60b8a97',
        '2025-06-05', true, 'PAID', 1);

INSERT INTO risk_insurance_claim(claim_id, risk_agreement_id, claim_amount, description_of_damage,
                                 date_of_incident, date_of_claim, claim_status)
VALUES ('64e17b09-f71c-49ed-851e-04a89b83338b', 'a35893b1-08c6-451c-bdc3-6e3ba62b06a6', 123.00,
        'description', '2025-06-30', '2025-06-30 12:58:08.253228', 'APPROVED');

INSERT INTO claim_document(document_id, claim_id, document_type, document_name, document_url,
                           upload_date)
VALUES ('ab1a4e48-ec16-468e-8072-618f9961a101', '64e17b09-f71c-49ed-851e-04a89b83338b',
        'PHOTOGRAPH', 'document name', 'https://photo.ru/photo.jpg', '2025-06-30 12:59:13.971809');

INSERT INTO cargo(cargo_id, risk_insurance_id, cargo_type, delivery_region, cargo_cost,
                  transport_type, cargo_period)
VALUES ('e51a9b24-63a3-4c18-8950-dbd87b7c42a9', '700acc4a-e813-4c6e-9435-ae0ac60b8a97', 'STANDART',
        'RF', 123, 'AUTOMOBILE', 'ONE_TIME');