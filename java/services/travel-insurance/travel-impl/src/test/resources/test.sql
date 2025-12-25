DELETE
FROM options;
DELETE
FROM travel_program;
DELETE
FROM aircraft;
DELETE
FROM people_on_board;
DELETE
FROM aviation_program;
DELETE
FROM travel_insurance;
DELETE
FROM travel_agreement;
DELETE
FROM travel_claim;
DELETE
FROM travel_claim_document;

INSERT INTO options
VALUES ('004fc016-65be-49e3-958d-823a369cbc3d', false, false, false, false, false);

INSERT INTO travel_program
VALUES ('00cf946b-9fa0-475f-8ef0-60bdf5898a13', 'BASIC', true, true, false, false, false, false,
        false, false, false, false, false, '2001-08-29', 'EUR', 'SURFING',
        '004fc016-65be-49e3-958d-823a369cbc3d');

INSERT INTO aircraft
VALUES ('000acb41-c973-4152-9d8d-b2f258e191cb', 'Иванов Иван Иванович', 'KO-1K3IF', 'CA901',
        '2025-02-28');

INSERT INTO people_on_board
VALUES ('aa527d55-f48f-4db7-bb71-068ad5591d9f', 5, 1000000.00, 150, 1000000.00, false, false);

INSERT INTO aviation_program
VALUES ('026181b1-b21e-47af-af26-d1166648c872', 'SLA', 'AON', 1000000, true,
        '000acb41-c973-4152-9d8d-b2f258e191cb', 'aa527d55-f48f-4db7-bb71-068ad5591d9f');

INSERT INTO travel_insurance
VALUES ('2619890d-6223-4602-99ea-2c77638268a1', '463df2c1-2869-4e0b-9b90-84911db39cfe',
        '2024-11-14 13:10:00', 'PENDING', 'Причина отклонения заявки', '2024-11-15', '2024-11-20',
        null, 1234567.89, 1234.56, 'ONE', '00cf946b-9fa0-475f-8ef0-60bdf5898a13',
        '026181b1-b21e-47af-af26-d1166648c872');

INSERT INTO travel_agreement
VALUES ('0603bf3a-9aa7-4fdb-8dc6-a1cb303aa6b7', '2619890d-6223-4602-99ea-2c77638268a1',
        '2025-01-20', true, 'PAID', 'TRL-125010009');

INSERT INTO travel_claim
VALUES ('f743deb3-181e-4f0f-a435-53c36c331946', 159842.32,
        'Во время спуска со склона повреждено колено', '2024-10-10', '2024-12-16 13:12:11.522679',
        'APPROVED', 'Не верно заполнен договор', '0603bf3a-9aa7-4fdb-8dc6-a1cb303aa6b7');

INSERT INTO travel_claim_document
VALUES ('bb4afd48-bf5e-4789-bb30-2d299a9a8119', 'f743deb3-181e-4f0f-a435-53c36c331946',
        'PHOTOGRAPH', 'damage_photo_1.jpg', 'https://example.com/documents/damage_photo_1.jpg',
        '2024-11-11 13:22:36.011228');
