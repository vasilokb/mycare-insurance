from django.contrib import admin
from django.urls import include, path
from drf_spectacular.views import SpectacularAPIView, SpectacularSwaggerView

urlpatterns = [
    path("api/v1/info-service/schema/", SpectacularAPIView.as_view(), name="schema"),
    path(
        "api/v1/info-service/schema/swagger-ui/",
        SpectacularSwaggerView.as_view(url_name="schema"),
        name="swagger-ui",
    ),
    path("admin/", admin.site.urls),
    path(
        "api/v1/info-service/",
        include(("offices.urls", "offices"), namespace="offices"),
    ),
    path(
        "api/v1/info-service/",
        include(("public_info.urls", "public_info"), namespace="public_info"),
    ),
    path(
        "api/v1/info-service/",
        include(("information.urls", "information"), namespace="information"),
    ),
]
