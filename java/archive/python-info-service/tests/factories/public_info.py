import factory

from public_info.models import Feedback, News


class NewsFactory(factory.django.DjangoModelFactory):
    class Meta:
        model = News

    id = factory.faker.Faker("uuid4")
    insurance_specialist_id = factory.faker.Faker("uuid4")
    publication_datetime = "2024-05-22 14:30:59.123456+00:00"
    title = "Great news"
    text = "Pizza for lunch today"
    update_datetime = "2024-05-22 14:30:59.123456+00:00"
    status = "PUBLISHED"
    file = "pizza photos"


class FeedbacksFactory(factory.django.DjangoModelFactory):
    class Meta:
        model = Feedback

    id = factory.faker.Faker("uuid4")
    user_id = factory.faker.Faker("uuid4")
    is_individual = True
    first_name = "Bob"
    last_name = "Minion"
    short_name = None
    text = "I insured my Tim bear, I'm very happy"
    rating = 5
    start_datetime = "2024-05-22 14:30:59.123456+00:00"
    insurance_specialist_id = factory.faker.Faker("uuid4")
    update_datetime = "2024-05-22 14:30:59.123456+00:00"
    ins_response = "Thanks! Tim is safe"
    status = "PUBLISHED"
