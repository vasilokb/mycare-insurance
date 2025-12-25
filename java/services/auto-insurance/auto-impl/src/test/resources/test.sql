DELETE
FROM auto_claim_document;
DELETE
FROM auto_insurance_claim;
DELETE
FROM auto_agreement;
DELETE
FROM auto_insurance;
DELETE
FROM auto;
DELETE
FROM auto_program;

INSERT INTO auto_program
VALUES ('bb4afd48-bf5e-4789-bb30-2d299a9a8119', true, true, true, true, true, true, true);

INSERT INTO auto
VALUES ('f743deb3-181e-4f0f-a435-53c36c331946', 'K777PA', true, 'Grozniy', '62SR011899',
        '1032ER1G65WE4HG6E', 'CAR', 'Rolls-Royce', 'Phantom', 2023, 'Sedan', 571);

INSERT INTO auto_insurance
VALUES ('41e1f2b5-1ed6-4598-8df7-3a6d5a6d7e1e', '70ba21bb-4173-4383-8b02-cbc989c2fefc',
        'bb4afd48-bf5e-4789-bb30-2d299a9a8119', '2023-05-12T13:37:42Z',
        'PENDING', null, false, 159842.32, 12345.67,
        'CASCO', 'f743deb3-181e-4f0f-a435-53c36c331946', '2023-05-12',
        '2024-05-11', 'ONCE_IN_TWELVE_MONTHS', 1234567.89);

INSERT INTO auto_agreement
VALUES ('66134c31-b603-41a5-b9b1-6613db5ba48a', '41e1f2b5-1ed6-4598-8df7-3a6d5a6d7e1e',
        true, 'PENDING', 'AUT-124090001', '2023-05-11');

INSERT INTO auto_insurance_claim
VALUES ('80194c31-b603-41a5-b9b1-8019db5ba48a', '66134c31-b603-41a5-b9b1-6613db5ba48a',
        1337.49, 'Valid damage description', '2023-07-11', '2023-07-12T12:27:13Z', 'PENDING',
        null);

INSERT INTO auto_claim_document
VALUES ('cfd55ca1-0a99-4cfe-8846-58293e616d12', '80194c31-b603-41a5-b9b1-8019db5ba48a','PHOTOGRAPH',
        'damage_photo_1.jpg', 'https://example.com/documents/damage_photo_1.jpg',
        ' 2023-07-13T21:12:00Z');

