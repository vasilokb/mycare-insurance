from django.urls import path

import offices.views

urlpatterns = [
    path("offices/", offices.views.OfficesListCreateView.as_view(), name="office_list_create"),
    path("offices/<uuid:id>/", offices.views.OfficeDetailUpdateDeleteView.as_view(), name="office_detail_update_delete"),
    path("cities/", offices.views.CitiesListView.as_view(), name="cities_list"),
    path(
        "vacancies/",
        offices.views.VacancyListAPIView.as_view(),
        name="vacancy_list",
    ),
]
