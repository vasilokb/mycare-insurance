import django_filters
from django_filters import rest_framework as filters


class FeedbacksFilter(filters.FilterSet):
    status = django_filters.CharFilter(method="filter_status")
    is_response = django_filters.BooleanFilter(method="filter_is_response")
    date_from = django_filters.DateFilter(
        field_name="start_datetime", lookup_expr="gte", input_formats=["%d-%m-%Y"]
    )
    date_to = django_filters.DateFilter(
        field_name="start_datetime", lookup_expr="lte", input_formats=["%d-%m-%Y"]
    )
    sort = django_filters.CharFilter(method="filter_sort")

    @classmethod
    def filter_status(cls, queryset, _name, value):
        return queryset.filter(status=value)

    @classmethod
    def filter_is_response(cls, queryset, _name, value):
        if value:
            return queryset.exclude(ins_response__exact="")
        return queryset

    @classmethod
    def filter_sort(cls, queryset, _name, value):
        if value == "newest_to_oldest":
            return queryset.order_by("-start_datetime")
        elif value == "oldest_to_newest":
            return queryset.order_by("start_datetime")
        return queryset
