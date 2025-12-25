import pytest
from rest_framework import status

from core.utils import create_url_with_params
from offices.models import Office


@pytest.mark.django_db
@pytest.mark.parametrize(
    ("city_name", "code", "expected_length"),
    [
        ("", status.HTTP_200_OK, 3),
        ("Москва", status.HTTP_200_OK, 2),
        ("Санкт-Петербург", status.HTTP_200_OK, 1),
    ],
)
def test_get_offices_list_view(
    client, offices, city_name, code, expected_length, offices_url
):
    query_params = {"city": city_name}
    response = client.get(create_url_with_params(offices_url, query_params))
    assert response.status_code == code
    assert len(response.json()["results"]) == expected_length


@pytest.mark.django_db
def test_office_create_post(
        client,
        offices_url,
        office_payload,
        token
):
    response = client.post(
        offices_url, data=office_payload, format="json", HTTP_ACCESSTOKEN=token
    )

    assert response.status_code == status.HTTP_201_CREATED
    office = Office.objects.get(id=response.data["id"])
    assert office.office_name == "Офис в Москва доп"
    assert office.city_id is not None
    assert office.street is not None
    assert office.house_number == "1"
    assert office.geo_lat == "52.3676"
    assert office.geo_lon == "13.9834"
    assert office.phone_number == "79527523639"
    assert office.email == "valera@mail.ru"
    assert office.start_time == "09:00"
    assert office.end_time == "18:00"
    assert office.work_days == "FIVE_TWO"


@pytest.mark.django_db
def test_get_vacancy_list_view(client, vacancy, vacancies_url):
    response = client.get(vacancies_url)
    assert response.status_code == status.HTTP_200_OK
    assert len(response.json()["results"]) == 1
