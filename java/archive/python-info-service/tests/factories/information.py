import factory

from information.models import FrequentQuestion, InfoDocument


class FAQFactory(factory.django.DjangoModelFactory):
    class Meta:
        model = FrequentQuestion

    id = factory.faker.Faker("uuid4")
    tag = "DMS"
    number = 1
    question = "Как оформить полис?"
    answer = "Пройдите по ссылке"


class InfoDocumentFactory(factory.django.DjangoModelFactory):
    class Meta:
        model = InfoDocument

    id = factory.faker.Faker("uuid4")
    name = "dms"
    document_url = "docs/dms.pdf"
