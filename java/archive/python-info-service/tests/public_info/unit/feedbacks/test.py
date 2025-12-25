import pytest
from rest_framework import status

from core import settings


@pytest.mark.django_db
@pytest.mark.parametrize(
    "user_data_fixture, is_individual, url, payload_fixture",
    [
        (
            "individual_user_data",
            True,
            settings.INDIVIDUAL_USER_SERVICE_URL,
            "individual_payload",
        ),
        (
            "company_user_data",
            False,
            settings.COMPANY_USER_SERVICE_URL,
            "company_payload",
        ),
    ],
)
def test_fetch_user_data(
    client,
    feedbacks_url,
    mock_fetch_user_data,
    request,
    user_data_fixture,
    is_individual,
    url,
    payload_fixture,
    token,
):
    user_data = request.getfixturevalue(user_data_fixture)
    payload = request.getfixturevalue(payload_fixture)
    mock_fetch_user_data.return_value = user_data

    response = client.post(
        feedbacks_url, data=payload, format="json", HTTP_ACCESSTOKEN=token
    )

    assert response.status_code == status.HTTP_201_CREATED
    mock_fetch_user_data.assert_called_once_with(token, url)
