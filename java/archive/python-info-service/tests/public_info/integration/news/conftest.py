import pytest
from django.urls import reverse

from tests.factories.public_info import NewsFactory


@pytest.fixture
def news_url():
    return reverse("public_info:news_list")


@pytest.fixture
def news_detail_url(news):
    return reverse("public_info:news_detail", kwargs={"pk": news[0].id})


@pytest.fixture
def not_found_news_detail_url():
    return reverse(
        "public_info:news_detail",
        kwargs={"pk": "6395f719-4953-4731-abc7-baa22339a4be"},
    )


@pytest.fixture
def news():
    test_news = [NewsFactory() for _ in range(4)]
    yield test_news
    for new in test_news:
        new.delete()
