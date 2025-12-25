import pytest
from rest_framework import status


@pytest.mark.django_db
@pytest.mark.parametrize(
    ("tag", "expected_length"),
    [
        ("DMS", 1),
        ("PROPERTY", 1),
        ("TRAVEL", 1),
        ("RISK", 1),
        ("", 4),
    ],
)
def test_get_faq_list_view(client, faq, faq_url, tag, expected_length):
    response = client.get(f"{faq_url}?tag={tag}")
    assert response.status_code == status.HTTP_200_OK
    assert len(response.json()["results"]) == expected_length


@pytest.mark.django_db
@pytest.mark.parametrize(
    ("name", "status_code", "expected_length"),
    [
        ("dms", status.HTTP_200_OK, 1),
        ("property", status.HTTP_200_OK, 1),
        ("travel", status.HTTP_200_OK, 1),
        ("not_found", status.HTTP_404_NOT_FOUND, 1),
    ],
)
def test_get_info_doc_list_view(
    client, info_document, info_documents_url, name, status_code, expected_length
):
    url = info_documents_url(name=name)
    response = client.get(url)
    assert response.status_code == status_code
    assert len(response.json()) == expected_length
