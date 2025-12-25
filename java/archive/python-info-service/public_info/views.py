from rest_framework.generics import (
    ListAPIView,
    ListCreateAPIView,
    RetrieveAPIView,
)

from .choices import NewsStatus
from .filters import FeedbacksFilter
from .models import Feedback, News
from .serializers import FeedbackCreateSerializer, FeedbackSerializer, NewsSerializer
from .services.feedbacks_service import FeedbacksService
from .services.news_service import NewsService


class NewsListAPIView(ListAPIView):
    """
    Displaying the news list.
    """

    serializer_class = NewsSerializer

    def get_queryset(self):
        return NewsService.get_news(self.request)


class NewsDetailAPIView(RetrieveAPIView):
    """
    Displaying a single news item.
    """

    serializer_class = NewsSerializer

    def get_queryset(self):
        return News.objects.filter(status=NewsStatus.PUBLISHED)


class FeedbacksListCreateAPIView(ListCreateAPIView):
    """
    Handles creating and listing feedbacks.
    """

    queryset = Feedback.objects.all()
    filterset_class = FeedbacksFilter

    serializer_map = {"GET": FeedbackSerializer, "POST": FeedbackCreateSerializer}

    def get_serializer_class(self):
        return self.serializer_map.get(self.request.method, FeedbackSerializer)

    def get_queryset(self):
        return FeedbacksService.get_annotated_feedbacks()

    def perform_create(self, serializer):
        FeedbacksService.create_feedback(self.request, serializer)
