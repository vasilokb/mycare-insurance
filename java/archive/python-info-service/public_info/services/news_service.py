from public_info.choices import NewsStatus
from public_info.models import News


class NewsService:
    """
    News selection based on the passed context parameter
    """

    @classmethod
    def get_news(cls, request):
        context = request.query_params.get("context")
        if context == "main":
            return News.objects.filter(status=NewsStatus.PUBLISHED).order_by(
                "-publication_datetime"
            )[:2]
        elif context == "all":
            return News.objects.filter(status=NewsStatus.PUBLISHED).order_by(
                "-publication_datetime"
            )
        else:
            return News.objects.none()
