import pytest
from rest_framework import status

from core import settings
from core.utils import create_url_with_params
from public_info.models import Feedback


@pytest.mark.django_db
def test_feedbacks_list_status_code_and_length(client, feedbacks_url):
    response = client.get(feedbacks_url)
    assert response.status_code == status.HTTP_200_OK


@pytest.mark.django_db
@pytest.mark.parametrize(
    ("f_status", "is_response", "date_from", "date_to", "expected_length"),
    [
        ("NEW", "true", "01-01-2024", "01-11-2024", 0),
        ("PUBLISHED", "false", "01-01-2024", "01-12-2024", 2),
        ("BLOCKED", "true", "01-01-2023", "01-12-2024", 1),
    ],
)
def test_feedbacks_list_filtering_by_query_params(
    client,
    feedbacks_url,
    feedback,
    f_status,
    is_response,
    date_from,
    date_to,
    expected_length,
):
    query_params = {
        "status": f_status,
        "is_response": is_response,
        "date_from": date_from,
        "date_to": date_to,
    }
    url = create_url_with_params(feedbacks_url, query_params)
    response = client.get(url)
    assert len(response.json()["results"]) == expected_length


@pytest.mark.django_db
def test_create_feedback_individual_user(
    client,
    feedbacks_url,
    mock_fetch_user_data,
    individual_user_data,
    individual_payload,
    token,
):
    mock_fetch_user_data.return_value = individual_user_data

    response = client.post(
        feedbacks_url, data=individual_payload, format="json", HTTP_ACCESSTOKEN=token
    )

    assert response.status_code == status.HTTP_201_CREATED
    feedback = Feedback.objects.get(id=response.data["id"])
    assert feedback.first_name == "Kenny"
    assert feedback.last_name == "McCormick"
    assert feedback.short_name is None
    assert feedback.text == "Great service!"
    assert feedback.rating == "5"


@pytest.mark.django_db
def test_create_feedback_company_user(
    client,
    feedbacks_url,
    mock_fetch_user_data,
    company_user_data,
    company_payload,
    token,
):
    mock_fetch_user_data.return_value = company_user_data

    response = client.post(
        feedbacks_url, data=company_payload, format="json", HTTP_ACCESSTOKEN=token
    )

    assert response.status_code == status.HTTP_201_CREATED
    feedback = Feedback.objects.get(id=response.data["id"])
    assert feedback.first_name is None
    assert feedback.last_name is None
    assert feedback.short_name == "Washington Redskins"
    assert feedback.text == "The company made a good impression!"
    assert feedback.rating == "5"
