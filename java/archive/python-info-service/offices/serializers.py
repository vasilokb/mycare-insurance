from rest_framework import serializers

from offices.models import City, Contact, Office, Vacancy


class CitySerializer(serializers.ModelSerializer):
    class Meta:
        model = City
        fields = [
            "id",
            "country",
            "region",
            "district",
            "name",
        ]


class OfficeSerializer(serializers.ModelSerializer):
    city = CitySerializer(read_only=True)

    city_id = serializers.UUIDField(write_only=True)

    class Meta:
        model = Office
        fields = [
            "id",
            "office_name",
            "city",
            "street",
            "house_number",
            "build_number",
            "floor",
            "apartment_number",
            "phone_number",
            "email",
            "geo_lat",
            "geo_lon",
            "work_days",
            "start_time",
            "end_time",
            "city_id",
        ]


class ContactSerializer(serializers.ModelSerializer):
    class Meta:
        model = Contact
        fields = [
            "first_name",
            "last_name",
            "email",
            "phone_number",
            "telegram",
        ]


class VacancySerializer(serializers.ModelSerializer):
    contact = ContactSerializer()

    class Meta:
        model = Vacancy
        fields = [
            "id",
            "title",
            "short_description",
            "salary",
            "tasks",
            "offers",
            "requirements",
            "publication_date",
            "contact",
        ]
