import uuid

from django.db import models

from offices.choices import OfficeWorkDays


class Office(models.Model):
    id = models.UUIDField(primary_key=True, default=uuid.uuid4, editable=False)
    office_name = models.CharField(max_length=50)
    city = models.ForeignKey("City", on_delete=models.CASCADE, related_name="offices")
    street = models.CharField(max_length=50)
    house_number = models.CharField(max_length=10)
    build_number = models.CharField(max_length=10, null=True, blank=True)
    floor = models.CharField(max_length=10, null=True, blank=True)
    apartment_number = models.CharField(max_length=10, null=True, blank=True)
    geo_lat = models.CharField(max_length=10)
    geo_lon = models.CharField(max_length=10)
    phone_number = models.CharField(max_length=16)
    email = models.CharField(max_length=50)
    start_time = models.CharField(max_length=50)
    end_time = models.CharField(max_length=50)
    work_days = models.CharField(
        choices=OfficeWorkDays.choices, max_length=30, default=OfficeWorkDays.FIVE_TWO
    )

    class Meta:
        db_table = "office"


class City(models.Model):
    id = models.UUIDField(primary_key=True, default=uuid.uuid4, editable=False)
    name = models.CharField(max_length=50)
    country = models.CharField(max_length=50, null=True, blank=True)
    region = models.CharField(max_length=50, null=True, blank=True)
    district = models.CharField(max_length=50, null=True, blank=True)

    class Meta:
        db_table = "city"
        constraints = [
            models.UniqueConstraint(
                fields=("country", "name"),
                name="country_city",
            )
        ]


class Vacancy(models.Model):
    id = models.UUIDField(primary_key=True, default=uuid.uuid4, editable=False)
    title = models.CharField(max_length=50)
    short_description = models.CharField(max_length=100)
    salary = models.CharField(max_length=30)
    tasks = models.TextField()
    offers = models.TextField()
    requirements = models.TextField()
    contact = models.ForeignKey(
        "Contact", on_delete=models.CASCADE, related_name="vacancies"
    )
    publication_date = models.DateField(auto_now_add=True)
    is_active = models.BooleanField()

    class Meta:
        db_table = "vacancy"


class Contact(models.Model):
    id = models.UUIDField(primary_key=True, default=uuid.uuid4, editable=False)
    first_name = models.CharField(max_length=20)
    last_name = models.CharField(max_length=20)
    email = models.CharField(max_length=50)
    phone_number = models.CharField(max_length=16)
    telegram = models.CharField(max_length=30)

    class Meta:
        db_table = "contact"
