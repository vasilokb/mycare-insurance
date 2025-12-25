DELETE
FROM claim_document;
DELETE
FROM insurance_claim;
DELETE
FROM agreement;
DELETE
FROM property_insurance;
DELETE
FROM property;
DELETE
FROM outbox;
DELETE
FROM address;

INSERT INTO address
VALUES ('855e2c32-6a0c-4ec5-87a4-30481073e8bf', 'Свердловская область', 'Верхнеуслонский',
        'Екатеринбург', 'Блюхера', '1', '348', '28', 'Россия');

INSERT INTO property
VALUES ('944c948e-51e8-43e7-87d2-5fd0a3c478e4', 'HOUSE_PROPERTY', 2010, 'MIXED', 55,
        200000, 30000, 'SELF', false);

INSERT INTO property_insurance
VALUES ('71a007cd-df23-45c2-bfa7-bddc488c4205', '855e2c32-6a0c-4ec5-87a4-30481073e8bf',
        '3fa85f64-5717-4562-b3fc-2c963f66afa6', 30000.00, '2025-04-21 12:31:20.858000',
        '2025-04-18', '2025-04-20', 'PENDING', '3fa85f64-5717-4562-b3fc-2c963f66afa6',
        1500000.00, null, 'ONCE_IN_MONTH', 15000.00,
        '2025-04-21', '944c948e-51e8-43e7-87d2-5fd0a3c478e9',
        '944c948e-51e8-43e7-87d2-5fd0a3c478e4', true, false, false, true,
        'https://example.com/document.jpg', '944c948e-51e8-43e7-87d2-5fd0a3c478e4');

INSERT INTO agreement
VALUES ('3fa85f64-5717-4562-b3fc-2c963f66afa6', '71a007cd-df23-45c2-bfa7-bddc488c4205',
        '2025002', '2025-02-10', false, 'PENDING');

INSERT INTO insurance_claim
VALUES ('3fa85f64-5717-4562-b3fc-2c963f66afa7', 60000.00,
        5000.00, '2025-04-21', '2025-04-21 12:49:06.000000', null, 'APPROVED',
        '3fa85f64-5717-4562-b3fc-2c963f66afa6');

INSERT INTO claim_document
VALUES ('3fa85f64-5717-4562-b3fc-2c963f66afa6', '3fa85f64-5717-4562-b3fc-2c963f66afa7',
        'PHOTOGRAPH',
        'name document', '2025-04-21', 'https://example.com/documents/damage_photo_1.jpg');

INSERT INTO outbox
VALUES ('0fa85f64-5717-4562-b3fc-2c963f66afa5',
        '{"message": "Загрузка выполнена успешно", "timestamp": "2025-04-21T12:59:00"}',
        '2025-04-21', 'APPROVED', 'SUCCESS');




