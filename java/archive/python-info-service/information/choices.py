from django.db import models


class FAQTags(models.TextChoices):
    DMS = "DMS", "ДМС"
    PROPERTY = "PROPERTY", "Имущество"
    TRAVEL = "TRAVEL", "Путешествия"
    RISK = "RISK", "Риски"
