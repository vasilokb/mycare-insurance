from django.db import models


class OfficeWorkDays(models.TextChoices):
    FIVE_TWO = "FIVE_TWO", "Пятидневная рабочая неделя"
    SIX_ONE = "SIX_ONE", "Шестидневная рабочая неделя"
    NO_DAYS_OFF = "NO_DAYS_OFF", "Без выходных"
