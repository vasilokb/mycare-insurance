import uuid

from django.db import models

from public_info.choices import BlockOperation, FeedbackStatus, NewsStatus


class News(models.Model):
    id = models.UUIDField(primary_key=True)
    insurance_specialist_id = models.UUIDField()
    publication_datetime = models.DateTimeField(auto_now_add=True)
    title = models.CharField(max_length=100)
    text = models.TextField()
    update_datetime = models.DateTimeField(auto_now=True)
    status = models.CharField(
        choices=NewsStatus.choices,
        default=NewsStatus.PUBLISHED,
        max_length=50,
    )
    file = models.CharField(max_length=200)

    class Meta:
        db_table = "news"


class BlockedUser(models.Model):
    id = models.UUIDField(primary_key=True)
    user_id = models.UUIDField()
    operation = models.CharField(
        choices=BlockOperation.choices,
        default=BlockOperation.BLOCK,
        max_length=50,
    )
    operation_datetime = models.DateTimeField()
    insurance_specialist_id = models.UUIDField()
    block_reason = models.CharField(max_length=255)
    block_timeout = models.DateTimeField()

    class Meta:
        db_table = "blocked_user"


class Feedback(models.Model):
    id = models.UUIDField(primary_key=True, default=uuid.uuid4)
    user_id = models.UUIDField()
    is_individual = models.BooleanField()
    first_name = models.CharField(max_length=40, null=True)
    last_name = models.CharField(max_length=40, null=True)
    short_name = models.CharField(max_length=255, null=True)
    text = models.TextField()
    rating = models.CharField(max_length=1)
    start_datetime = models.DateTimeField(auto_now_add=True)
    insurance_specialist_id = models.UUIDField(default=uuid.uuid4)
    update_datetime = models.DateTimeField(auto_now=True)
    ins_response = models.CharField(max_length=255, blank=True)
    status = models.CharField(
        choices=FeedbackStatus.choices,
        default=FeedbackStatus.NEW,
        max_length=50,
    )

    class Meta:
        db_table = "feedback"
