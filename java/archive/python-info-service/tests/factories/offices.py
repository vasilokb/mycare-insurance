import factory

from offices.models import City, Contact, Office, Vacancy


class CityFactory(factory.django.DjangoModelFactory):
    class Meta:
        model = City

    id = factory.faker.Faker("uuid4")
    country = factory.faker.Faker("country", locale="ru")
    region = "Москва"
    district = "Москва"
    name = "Москва"


class OfficeFactory(factory.django.DjangoModelFactory):
    class Meta:
        model = Office

    id = factory.faker.Faker("uuid4")
    office_name = "Офис в Москва доп"
    city = factory.SubFactory(CityFactory)
    street = factory.faker.Faker("street_name", locale="ru")
    house_number = "1"
    build_number = "1"
    floor = "5"
    apartment_number = "15"
    geo_lat = "55.4535"
    geo_lon = "55.4535"
    phone_number = "79527523639"
    email = "valera@mail.ru"
    start_time = "09:00"
    end_time = "18:00"
    work_days = "5/2"


class ContactFactory(factory.django.DjangoModelFactory):
    class Meta:
        model = Contact

    id = factory.faker.Faker("uuid4")
    first_name = "Stewie"
    last_name = "Griffin"
    email = "stewie@brian.com"
    phone_number = "+7(921)777-77-00"
    telegram = "stewiegriffin"


class VacancyFactory(factory.django.DjangoModelFactory):
    class Meta:
        model = Vacancy

    id = factory.faker.Faker("uuid4")
    title = "Scientist"
    short_description = "Conducting unusual experiments"
    salary = "1M-2M$"
    tasks = "Don't ask questions"
    offers = "The ability to work 24 hours"
    requirements = "Excellent knowledge of the subject area"
    contact = factory.SubFactory(ContactFactory)
    publication_date = "2024-05-23"
    is_active = True
