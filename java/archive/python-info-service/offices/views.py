from rest_framework.generics import (
    ListAPIView,
    ListCreateAPIView,
    RetrieveUpdateDestroyAPIView,
)

from offices.filters import CityNameFilter
from offices.models import City, Office, Vacancy
from offices.serializers import CitySerializer, OfficeSerializer, VacancySerializer


class OfficesListCreateView(ListCreateAPIView):
    pagination_class = None

    queryset = Office.objects.all()
    serializer_class = OfficeSerializer
    filterset_class = CityNameFilter


class OfficeDetailUpdateDeleteView(RetrieveUpdateDestroyAPIView):
    queryset = Office.objects.all()
    serializer_class = OfficeSerializer
    lookup_field = "id"


class CitiesListView(ListAPIView):
    queryset = City.objects.all()
    serializer_class = CitySerializer


class VacancyListAPIView(ListAPIView):
    """
    Displaying the list of active vacancies
    """

    serializer_class = VacancySerializer

    def get_queryset(self):
        return Vacancy.objects.filter(is_active=True)
