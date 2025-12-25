import pytest
from django.urls import reverse

from tests.factories.public_info import FeedbacksFactory


@pytest.fixture
def feedbacks_url():
    return reverse("public_info:feedbacks")


@pytest.fixture
def feedback():
    feedbacks = [
        FeedbacksFactory(
            status="NEW",
            start_datetime="2023-05-22",
            ins_response="",
        ),
        FeedbacksFactory(
            status="NEW",
            start_datetime="2024-05-22",
            ins_response="",
        ),
        FeedbacksFactory(
            start_datetime="2023-05-22",
        ),
        FeedbacksFactory(
            start_datetime="2024-05-22",
            ins_response="",
        ),
        FeedbacksFactory(
            status="BLOCKED",
            start_datetime="2024-05-22",
            ins_response="",
        ),
        FeedbacksFactory(
            status="BLOCKED",
            start_datetime="2023-05-22",
        ),
    ]
    yield feedbacks
    for fb in feedbacks:
        fb.delete()


@pytest.fixture
def mock_fetch_user_data(mocker):
    return mocker.patch(
        "public_info.services.feedbacks_service.FeedbacksService.fetch_user_data"
    )


@pytest.fixture
def token():
    return "test-token"


@pytest.fixture
def individual_payload():
    return {"is_individual": True, "text": "Great service!", "rating": "5"}


@pytest.fixture
def company_payload():
    return {
        "is_individual": False,
        "text": "The company made a good impression!",
        "rating": "5",
    }


@pytest.fixture
def individual_user_data():
    return {
        "individualId": "e90b8b0a-07b6-4245-9ab2-dd56754ede69",
        "firstName": "Kenny",
        "lastName": "McCormick",
        "middleName": None,
        "birthday": None,
        "gender": None,
        "email": "kenny@sp.com",
        "series": None,
        "number": None,
        "issuedBy": None,
        "issueDate": None,
        "validUntil": None,
        "registrationDate": "2024-07-15T11:28:13.904686",
        "individualArchives": [],
        "isFeedbackAllowed": True,
    }


@pytest.fixture
def company_user_data():
    return {
        "companyId": "e90b8b0a-07b6-4245-9ab2-dd56754ede69",
        "shortName": "Washington Redskins",
        "registrationDate": "2024-07-15T11:28:13.904686",
        "companyArchives": [],
        "isFeedbackAllowed": True,
    }
