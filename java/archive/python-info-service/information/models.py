from django.db import models

from information.choices import FAQTags


class FrequentQuestion(models.Model):
    id = models.UUIDField(primary_key=True)
    tag = models.CharField(choices=FAQTags.choices, max_length=15, default=FAQTags.DMS)
    number = models.IntegerField()
    question = models.CharField(max_length=100)
    answer = models.CharField(max_length=250)

    class Meta:
        db_table = "frequent_question"


class InfoDocument(models.Model):
    id = models.UUIDField(primary_key=True)
    name = models.CharField(max_length=50, unique=True)
    document_url = models.CharField(max_length=100)

    class Meta:
        db_table = "info_document"
