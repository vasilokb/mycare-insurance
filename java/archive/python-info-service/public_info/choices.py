from django.db import models


class BlockOperation(models.TextChoices):
    BLOCK = "BLOCK", "Блокировка"
    UNBLOCK = "UNBLOCK", "Разблокировка"


class NewsStatus(models.TextChoices):
    PUBLISHED = "PUBLISHED", "Новость опубликована"
    DRAFTED = "DRAFTED", "Добавлен новостной черновик"
    EDITED = "EDITED", "Опубликованная новость изменена"
    DELETED = "DELETED", "Запись удалена"


class FeedbackStatus(models.TextChoices):
    NEW = "NEW", "Полученный отзыв на модерации"
    PUBLISHED = "PUBLISHED", "Отзыв опубликован"
    BLOCKED = "BLOCKED", "Заблокированный отзыв"
