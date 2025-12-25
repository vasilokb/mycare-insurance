import pytest
from rest_framework import status

from core.utils import create_url_with_params


@pytest.mark.django_db
@pytest.mark.parametrize(
    ("context", "expected_length"),
    [
        ("all", 4),
        ("main", 2),
    ],
)
def test_news_list_view(client, news, context, expected_length, news_url):
    query_params = {"context": context}
    response = client.get(create_url_with_params(news_url, query_params))
    assert response.status_code == status.HTTP_200_OK
    assert len(response.json()["results"]) == expected_length


@pytest.mark.django_db
@pytest.mark.parametrize(
    ("url_fixture", "status_code"),
    [
        ("news_detail_url", status.HTTP_200_OK),
        ("not_found_news_detail_url", status.HTTP_404_NOT_FOUND),
    ],
)
def test_news_detail_view(client, url_fixture, status_code, request):
    url = request.getfixturevalue(url_fixture)
    response = client.get(url)
    assert response.status_code == status_code
