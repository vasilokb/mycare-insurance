from rest_framework import serializers

from public_info.models import BlockedUser, Feedback, News


class NewsSerializer(serializers.ModelSerializer):
    class Meta:
        model = News
        fields = [
            "id",
            "title",
            "text",
            "publication_datetime",
            "file",
        ]


class BlockedUserSerializer(serializers.ModelSerializer):
    class Meta:
        model = BlockedUser
        fields = [
            "id",
            "operation",
            "operation_datetime",
            "insurance_specialist_id",
            "block_reason",
            "block_timeout",
        ]


class FeedbackSerializer(serializers.ModelSerializer):
    user_name = serializers.CharField()
    start_datetime = serializers.DateTimeField(format="%d-%m-%Y %H:%M:%S")

    class Meta:
        model = Feedback
        fields = [
            "id",
            "user_name",
            "is_individual",
            "text",
            "rating",
            "start_datetime",
            "ins_response",
        ]


class FeedbackCreateSerializer(serializers.ModelSerializer):
    class Meta:
        model = Feedback
        fields = [
            "id",
            "is_individual",
            "text",
            "rating",
        ]
        read_only_fields = ["id"]
