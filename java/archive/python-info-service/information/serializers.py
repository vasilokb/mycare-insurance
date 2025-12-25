from rest_framework import serializers

from information.models import FrequentQuestion, InfoDocument


class QuestionSerializer(serializers.ModelSerializer):
    class Meta:
        model = FrequentQuestion
        fields = [
            "number",
            "question",
            "answer",
        ]


class DocumentSerializer(serializers.ModelSerializer):
    class Meta:
        model = InfoDocument
        fields = [
            "document_url",
        ]
