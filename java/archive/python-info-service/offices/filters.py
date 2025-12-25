import django_filters as filters


class CityNameFilter(filters.FilterSet):
    city = filters.CharFilter("city__name", "icontains")
