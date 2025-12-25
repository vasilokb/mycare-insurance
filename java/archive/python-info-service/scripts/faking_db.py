import os
import random
import sys
import uuid
from datetime import timedelta
from random import choice, randint

import django
from django.utils.timezone import make_aware
from faker import Faker

sys.path.append(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

os.environ.setdefault("DJANGO_SETTINGS_MODULE", "core.settings")
django.setup()

from information.choices import FAQTags
from information.models import FrequentQuestion, InfoDocument
from offices.choices import OfficeWorkDays
from offices.models import City, Contact, Office, Vacancy
from public_info.choices import BlockOperation, FeedbackStatus, NewsStatus
from public_info.models import BlockedUser, Feedback, News

fake = Faker("ru_RU")


def create_frequent_questions(entries_num: int):
    FrequentQuestion.objects.bulk_create(
        [
            FrequentQuestion(
                id=uuid.uuid4(),
                tag=random.choice([value for value in FAQTags]),
                number=fake.random_int(1, 1000),
                question=fake.sentence(nb_words=randint(1, 5)),
                answer=fake.text(max_nb_chars=200),
            )
            for _ in range(entries_num)
        ]
    )


def create_info_documents(entries_num: int):
    InfoDocument.objects.bulk_create(
        [
            InfoDocument(
                id=uuid.uuid4(),
                name=fake.word(),
                document_url=fake.url(schemes=["docs/"]),
            )
            for _ in range(entries_num)
        ]
    )


cities_data = [
    {
        "name": "Москва",
        "country": "Россия",
        "region": "Центральный",
        "district": "Центральный",
        "street": "Красная площадь",
        "house_number": "1",
        "build_number": "1",
        "geo_lat": "55.7539",
        "geo_lon": "37.6208",
    },
    {
        "name": "Санкт-Петербург",
        "country": "Россия",
        "region": "Северо-Западный",
        "district": "Северо-Западный",
        "street": "Дворцовая площадь",
        "house_number": "2",
        "build_number": "1",
        "geo_lat": "59.9398",
        "geo_lon": "30.3146",
    },
    {
        "name": "Новосибирск",
        "country": "Россия",
        "region": "Сибирский",
        "district": "Новосибирская область",
        "street": "Красный проспект",
        "house_number": "17",
        "build_number": "1",
        "geo_lat": "55.0415",
        "geo_lon": "82.9346",
    },
    {
        "name": "Екатеринбург",
        "country": "Россия",
        "region": "Уральский",
        "district": "Свердловская область",
        "street": "Проспект Ленина",
        "house_number": "49",
        "build_number": "1",
        "geo_lat": "56.8381",
        "geo_lon": "60.5975",
    },
    {
        "name": "Казань",
        "country": "Россия",
        "region": "Приволжский",
        "district": "Татарстан",
        "street": "Кремлёвская",
        "house_number": "2",
        "build_number": "1",
        "geo_lat": "55.7963",
        "geo_lon": "49.1088",
    },
    {
        "name": "Минск",
        "country": "Беларусь",
        "region": "Минская область",
        "district": "Минский район",
        "street": "Проспект Независимости",
        "house_number": "4",
        "build_number": "1",
        "geo_lat": "53.9023",
        "geo_lon": "27.5619",
    },
    {
        "name": "Гомель",
        "country": "Беларусь",
        "region": "Гомельская область",
        "district": "Гомельский район",
        "street": "Советская",
        "house_number": "34",
        "build_number": "1",
        "geo_lat": "52.4252",
        "geo_lon": "31.0158",
    },
    {
        "name": "Могилёв",
        "country": "Беларусь",
        "region": "Могилёвская область",
        "district": "Могилёвский район",
        "street": "Площадь Славы",
        "house_number": "1",
        "build_number": "1",
        "geo_lat": "53.9121",
        "geo_lon": "30.3363",
    },
    {
        "name": "Алматы",
        "country": "Казахстан",
        "region": "Алматинская область",
        "district": "Алматинский район",
        "street": "Проспект Абая",
        "house_number": "115",
        "build_number": "1",
        "geo_lat": "43.2383",
        "geo_lon": "76.9454",
    },
    {
        "name": "Астана",
        "country": "Казахстан",
        "region": "Акмолинская область",
        "district": "Алматинский район",
        "street": "Проспект Республики",
        "house_number": "4",
        "build_number": "1",
        "geo_lat": "51.1694",
        "geo_lon": "71.4491",
    },
]


def create_cities():
    existing_cities = {city.name: city for city in City.objects.all()}
    cities_to_create = [
        City(
            id=uuid.uuid4(),
            name=data["name"],
            country=data["country"],
            region=data["region"],
            district=data["district"],
        )
        for data in cities_data
        if data["name"] not in existing_cities
    ]
    City.objects.bulk_create(cities_to_create)
    return City.objects.all()


def create_offices(cities):
    city_dict = {city.name: city for city in cities}
    Office.objects.bulk_create(
        [
            Office(
                id=uuid.uuid4(),
                office_name=fake.bs()[:50],
                city=city_dict[data["name"]],
                street=data["street"],
                house_number=data["house_number"],
                build_number=data["build_number"],
                floor=str(randint(1, 50)),
                apartment_number=str(randint(1, 10)),
                geo_lat=data["geo_lat"],
                geo_lon=data["geo_lon"],
                phone_number=fake.phone_number()[:16],
                email=fake.ascii_company_email()[:50],
                start_time=fake.time(pattern="%H:%M"),
                end_time=fake.time(pattern="%H:%M"),
                work_days=choice([value for value in OfficeWorkDays]),
            )
            for data in cities_data
        ]
    )


# def create_cities(entries_num: int):
#     city = City.objects.bulk_create(
#         [
#             City(
#                 id=uuid.uuid4(),
#                 name=fake.city_name(),
#                 country=fake.country(),
#                 region=fake.region(),
#                 district=fake.administrative_unit(),
#             )
#             for _ in range(entries_num)
#         ]
#     )
#     return city


def create_contacts(entries_num: int):
    contact = Contact.objects.bulk_create(
        [
            Contact(
                id=uuid.uuid4(),
                first_name=fake.first_name(),
                last_name=fake.last_name(),
                email=fake.ascii_email()[:50],
                phone_number=fake.phone_number()[:16],
                telegram=fake.user_name()[:30],
            )
            for _ in range(entries_num)
        ]
    )
    return contact


def create_vacancies(entries_num: int, contact: list):
    Vacancy.objects.bulk_create(
        [
            Vacancy(
                id=uuid.uuid4(),
                title=fake.job()[:50],
                short_description=fake.catch_phrase()[:100],
                salary=fake.currency_code()[:30],
                tasks=fake.text(max_nb_chars=255),
                offers=fake.text(max_nb_chars=255),
                requirements=fake.text(max_nb_chars=255),
                contact=choice(contact),
                publication_date=fake.date(),
                is_active=fake.boolean(),
            )
            for _ in range(entries_num)
        ]
    )


def create_news(entries_num: int):
    News.objects.bulk_create(
        [
            News(
                id=uuid.uuid4(),
                insurance_specialist_id=uuid.uuid4(),
                title=fake.catch_phrase()[:100],
                text=fake.text(max_nb_chars=255),
                status=random.choice([value for value in NewsStatus]),
                file=random.choice(
                    [
                        "https://m.media-amazon.com/images/M/MV5BZjNhODYzZGItZWQ3Ny00ZjViLTkxMTUtM2EzN2RjYjU2OGZiXkEyXkFqcGdeQXVyMTI5MTc0OTIy._V1_.jpg",
                        "https://cdn.britannica.com/85/149185-050-1220D0A3/characters-Stan-South-Park-Kyle-Kenny-Cartman.jpg",
                        "https://opis-cdn.tinkoffjournal.ru/mercury/south-park-explainer-in-out.rupdlwwhvhcl..jpg",
                        "https://static01.nyt.com/images/2015/12/09/arts/09SOUTHPARK/09SOUTHPARK-superJumbo.jpg",
                        "https://www.slashfilm.com/img/gallery/the-20-best-south-park-characters-ranked/intro-1658356078.jpg",
                    ]
                ),
            )
            for _ in range(entries_num)
        ]
    )


def create_blocked_users(entries_num: int):
    BlockedUser.objects.bulk_create(
        [
            BlockedUser(
                id=uuid.uuid4(),
                user_id=uuid.uuid4(),
                operation=choice([operation for operation in BlockOperation.choices]),
                operation_datetime=make_aware(fake.date_time()),
                insurance_specialist_id=uuid.uuid4(),
                block_reason=fake.sentences(nb=2),
                block_timeout=make_aware(
                    fake.date_time() + timedelta(days=randint(1, 365)),
                ),
            )
            for _ in range(entries_num)
        ]
    )


# def create_feedbacks(entries_num: int):
#     Feedback.objects.bulk_create(
#         [
#             Feedback(
#                 id=uuid.uuid4(),
#                 user_id=uuid.uuid4(),
#                 is_individual=(is_individual := fake.boolean()),
#                 first_name=fake.first_name() if is_individual else None,
#                 last_name=fake.last_name() if is_individual else None,
#                 short_name=fake.company() if not is_individual else None,
#                 text=fake.paragraph(),
#                 rating=str(randint(1, 5)),
#                 start_datetime=fake.date_time(),
#                 insurance_specialist_id=uuid.uuid4(),
#                 update_datetime=fake.date_time(),
#                 ins_response=random.choice([fake.sentence(), ""]),
#                 status=random.choice([value for value in FeedbackStatus]),
#             )
#             for _ in range(entries_num)
#         ]
#     )

Feedback.objects.bulk_create(
    [
        Feedback(
            id=uuid.uuid4(),
            user_id=uuid.uuid4(),
            is_individual=True,
            first_name="Надежда",
            last_name="Бабкина",
            short_name=None,
            text="Очень довольна работой компании! Оперативно и без лишних вопросов помогли решить все проблемы,"
            "страховой случай был урегулирован быстро.",
            rating=5,
            start_datetime=fake.date_time(),
            insurance_specialist_id=uuid.uuid4(),
            update_datetime=fake.date_time(),
            ins_response="",
            status=FeedbackStatus.PUBLISHED,
        )
    ]
)

Feedback.objects.bulk_create(
    [
        Feedback(
            id=uuid.uuid4(),
            user_id=uuid.uuid4(),
            is_individual=True,
            first_name="Анжелика",
            last_name="Александрова",
            short_name=None,
            text="Отличная страховая компания! Быстро обработали мой запрос и выплатили компенсацию "
            "без лишней бумажной волокиты. Очень довольна их обслуживанием.",
            rating=5,
            start_datetime=fake.date_time(),
            insurance_specialist_id=uuid.uuid4(),
            update_datetime=fake.date_time(),
            ins_response="Спасибо за ваш отзыв! Мы рады, что смогли помочь вам.",
            status=FeedbackStatus.PUBLISHED,
        )
    ]
)


Feedback.objects.bulk_create(
    [
        Feedback(
            id=uuid.uuid4(),
            user_id=uuid.uuid4(),
            is_individual=False,
            first_name=None,
            last_name=None,
            short_name="Мир игрушек",
            text="Всегда вежливые и профессиональные сотрудники, никаких проблем с выплатами не возникало.",
            rating=5,
            start_datetime=fake.date_time(),
            insurance_specialist_id=uuid.uuid4(),
            update_datetime=fake.date_time(),
            ins_response="Благодарим за отзыв! Мы стараемся для вас!",
            status=FeedbackStatus.PUBLISHED,
        )
    ]
)

Feedback.objects.bulk_create(
    [
        Feedback(
            id=uuid.uuid4(),
            user_id=uuid.uuid4(),
            is_individual=False,
            first_name=None,
            last_name=None,
            short_name="Здоровье плюс",
            text="При возникновении страхового случая была небольшая задержка, однако все вопросы были урегулированы",
            rating=4,
            start_datetime=fake.date_time(),
            insurance_specialist_id=uuid.uuid4(),
            update_datetime=fake.date_time(),
            ins_response="Благодарим за отзыв! Мы сожалеем, что у вас возникли трудности. "
            "Предлагаем Вам скидку на любой наш продукт в размере 5%",
            status=FeedbackStatus.PUBLISHED,
        )
    ]
)


Feedback.objects.bulk_create(
    [
        Feedback(
            id=uuid.uuid4(),
            user_id=uuid.uuid4(),
            is_individual=True,
            first_name="Андрей",
            last_name="Иванов",
            short_name=None,
            text="Потрясающий сервис и внимательное отношение к клиентам. "
            "Когда попал в аварию, компания оперативно помогла с ремонтом машины и всеми необходимыми выплатами.",
            rating=5,
            start_datetime=fake.date_time(),
            insurance_specialist_id=uuid.uuid4(),
            update_datetime=fake.date_time(),
            ins_response="Рады, что смогли помочь вам в сложной ситуации! Спасибо за ваш отзыв.",
            status=FeedbackStatus.PUBLISHED,
        )
    ]
)


if __name__ == "__main__":
    create_frequent_questions(20)
    create_info_documents(10)
    cities = create_cities()
    create_offices(cities)
    contacts = create_contacts(10)
    create_vacancies(20, contacts)
    create_news(30)
    create_blocked_users(5)
    # create_feedbacks(15)
