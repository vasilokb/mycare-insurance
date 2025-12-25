from django.urls import path

import information.views

urlpatterns = [
    path(
        "faqs/",
        information.views.FAQListAPIView.as_view(),
        name="faqs_by_tag",
    ),
    path(
        "docs/<str:name>/",
        information.views.InfoDocumentListAPIView.as_view(),
        name="info_documents",
    ),
]
