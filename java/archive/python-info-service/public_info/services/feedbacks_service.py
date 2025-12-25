from typing import Any, Dict

import requests
from django.db.models import Case, CharField, F, Value, When
from django.db.models.functions import Concat

from core import settings
from public_info.models import Feedback


class FeedbacksService:
    @classmethod
    def get_annotated_feedbacks(cls):
        return Feedback.objects.all().annotate(
            user_name=Case(
                When(
                    is_individual=True,
                    then=Concat(F("first_name"), Value(" "), F("last_name")),
                ),
                When(is_individual=False, then=F("short_name")),
                output_field=CharField(),
            )
        )

    @classmethod
    def create_feedback(cls, request, serializer):
        token = request.headers.get("authorization")
        is_individual = serializer.validated_data.get("is_individual")

        if is_individual:
            individual_data = cls.fetch_user_data(
                token, settings.INDIVIDUAL_USER_SERVICE_URL
            )
            serializer.save(
                user_id=individual_data["individualId"],
                first_name=individual_data["firstName"],
                last_name=individual_data["lastName"],
            )
        else:
            company_data = cls.fetch_user_data(token, settings.COMPANY_USER_SERVICE_URL)
            serializer.save(
                user_id=company_data["companyId"],
                short_name=company_data["shortName"],
            )

    @classmethod
    def fetch_user_data(cls, token: str, url: str) -> Dict[str, Any]:
        headers = {
            "Token": token,
            "Content-Type": "application/json",
        }
        response = requests.get(url, headers=headers)
        return response.json()
