import pytest
from django.urls import reverse

from tests.factories.offices import (
    CityFactory,
    ContactFactory,
    OfficeFactory,
    VacancyFactory,
)


@pytest.fixture
def offices_url():
    return reverse("offices:office_list_create")


@pytest.fixture
def client():
    from rest_framework.test import APIClient
    return APIClient()


@pytest.fixture
def token():
    return "test-token"


@pytest.fixture
def city():
    city = CityFactory(name="Санкт-Петербург")
    yield city
    city.delete()


@pytest.fixture
def office_payload(city):
    return {
        "office_name": "Офис в Москва доп",
        "city_id": city.id,
        "street": "Test Street",
        "house_number": "1",
        "geo_lat": "52.3676",
        "geo_lon": "13.9834",
        "phone_number": "79527523639",
        "email": "valera@mail.ru",
        "start_time": "09:00",
        "end_time": "18:00",
        "work_days": "FIVE_TWO",
    }


@pytest.fixture
def vacancies_url():
    return reverse("offices:vacancy_list")


@pytest.fixture
def offices(city):
    test_offices = [OfficeFactory() for _ in range(2)]
    test_offices.append(OfficeFactory(city=city))
    yield test_offices
    for office in test_offices:
        office.delete()


@pytest.fixture
def contact():
    contact = ContactFactory()
    yield contact
    contact.delete()


@pytest.fixture
def vacancy():
    vacancy = VacancyFactory()
    yield vacancy
    vacancy.delete()
