import pytest
from django.urls import reverse

from information.choices import FAQTags
from tests.factories.information import FAQFactory, InfoDocumentFactory


@pytest.fixture
def faq_url():
    return reverse("information:faqs_by_tag")


@pytest.fixture
def faq():
    test_faq = [
        FAQFactory(),
        FAQFactory(tag=FAQTags.PROPERTY),
        FAQFactory(tag=FAQTags.TRAVEL),
        FAQFactory(tag=FAQTags.RISK),
    ]
    yield test_faq
    for faq in test_faq:
        faq.delete()


@pytest.fixture
def info_documents_url():
    def _url(name):
        return reverse("information:info_documents", kwargs={"name": name})

    return _url


@pytest.fixture
def info_document():
    test_doc = [
        InfoDocumentFactory(),
        InfoDocumentFactory(name="property"),
        InfoDocumentFactory(name="travel"),
    ]
    yield test_doc
    for doc in test_doc:
        doc.delete()
