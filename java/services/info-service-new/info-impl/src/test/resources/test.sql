DELETE FROM vacancy;
DELETE FROM office;
DELETE FROM news;
DELETE FROM block;
DELETE FROM info_document;
DELETE FROM feedback;
DELETE FROM faq;
DELETE FROM contact;
DELETE FROM city;
DELETE FROM moderator;

INSERT INTO city (city_id, name, country, region, district) VALUES
    ('00cf946b-9fa0-475f-8ef0-60bdf5898a42', 'Самара', 'Россия',
     'Самарская область', 'Советский район');

INSERT INTO contact (contact_id, first_name, last_name, email, phone_number, telegram) VALUES
    ('000acb41-c973-4152-9d8d-b2f258e191cb', 'Иван', 'Иванов',
     'ivan@exemple.com', '+79005004080', '@vanya');

INSERT INTO moderator (insurance_specialist_id, user_id) VALUES
    ('aa527d55-f48f-4db7-bb71-068ad5591d9f', '026181b1-b21e-52af-af26-d1166648c861');

INSERT INTO faq (faq_id, tag, faq_number, question, answer)
VALUES ('004fc016-65be-49e3-958d-823a369cbc3d', 'DMS', 3,
        'Как оформить полис?', 'Очень просто!');

INSERT INTO feedback (feedback_id, user_id, is_individual, short_name, text, rating, status,
                      start_datetime, insurance_specialist_id, update_datetime, ins_response)
VALUES ('026181b1-b21e-47af-af26-d1166648c872',
        '026181b1-b21e-52af-af26-d1166648c861', true, 'Alex',
        'все хорошо!', '2', 'BLOCKED', '2024-11-14 13:10:00',
        'aa527d55-f48f-4db7-bb71-068ad5591d9f',
        '2024-12-14 13:10:00', 'ок');

INSERT INTO block (block_id, user_id, operation, operation_datetime, insurance_specialist_id,
                   block_reason, block_timeout, feedback_id)
VALUES
    ('004fc016-65be-49e3-958d-823a369cbc3d', '00cf946b-9fa0-475f-8ef0-60bdf5898a13',
     'BLOCK', '2001-08-29 00:00:00',
     'aa527d55-f48f-4db7-bb71-068ad5591d9f',
     'ненормативная лексика', 'YEAR',
     '026181b1-b21e-47af-af26-d1166648c872');

INSERT INTO info_document (id, name, document_url) VALUES
    ('2619890d-6223-4602-99ea-2c77638268a1', 'photo_1.jpg', '/example.com');

INSERT INTO news (news_id, insurance_specialist_id, publication_datetime, title, text, update_datetime,
                  status, file)
VALUES ('f743deb3-181e-4f0f-a435-53c36c331946',
        'aa527d55-f48f-4db7-bb71-068ad5591d9f',
        '2024-12-14 13:10:00', 'предупреждение', 'следи за собой!',
        '2024-12-15 13:10:00', 'PUBLISHED', 'photo_1.jpg');

INSERT INTO office (office_id, office_name, city_id, street, house_number, build_number,
                    floor, apartment_number, geo_lat, geo_lon, country_code, phone_number, email, work_days, photo_url, start_time_weekday, end_time_weekday,
                     lunch_start_weekday, lunch_end_weekday, lunch_start_weekend, lunch_end_weekend,
                    start_time_weekend, end_time_weekend, created_at, updated_at) VALUES
    ('bb4afd48-bf5e-4789-bb30-2d299a9a8119',
     'Шаболовка',
     '00cf946b-9fa0-475f-8ef0-60bdf5898a42',
     'Шаболовка',
     '4',
     'а',
     '4',
     '404',
     36.01122,
     37.01122,
     '+7',
     '9005004080',
     'shab@mail.com',
     'SIX_ONE',
     'https://example.com/documents/damage_photo_1.jpg',
     '08:00:00',
     '18:00:00',
     '08:00:00',
     '18:00:00',
     '08:00:00',
     '18:00:00',
     '08:00:00',
     '18:00:00',
     '2023-11-11 13:22:36',
     '2024-11-11 13:22:36'
    );

INSERT INTO vacancy (vacancy_id, title, short_description, salary, tasks, offers, requirements,
                     contact_id, publication_date, is_active, status, created_at, update_at, education,
                     experience, skills, employment_type, schedule_type, office_id, is_updated
                     )
VALUES (
           'aa4afd48-bf5e-4789-bb30-2d299a9a8227',
           'техник',
           'техник описание',
           50000,
           'описание задач',
           'условия вакансии',
           'требования',
           '000acb41-c973-4152-9d8d-b2f258e191cb',
           '2024-11-11',
           TRUE,
           'CLOSED',
           '2024-12-14 13:10:00',
           '2025-01-14 13:10:00',
           'высшее',
           'очень крут',
           'может все',
           'FULL_TIME',
           'STANDARD',
           'bb4afd48-bf5e-4789-bb30-2d299a9a8119',
           TRUE
       );