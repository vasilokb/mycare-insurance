from django.urls import path

from public_info import views

urlpatterns = [
    path("news/", views.NewsListAPIView.as_view(), name="news_list"),
    path(
        "news/<uuid:pk>/",
        views.NewsDetailAPIView.as_view(),
        name="news_detail",
    ),
    path(
        "feedbacks/",
        views.FeedbacksListCreateAPIView.as_view(),
        name="feedbacks",
    ),
]
