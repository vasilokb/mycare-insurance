from django.db.models import Q

from information.choices import FAQTags
from information.models import FrequentQuestion


class FAQService:
    """
    FAQ selection based on the passed tag parameter
    """

    @classmethod
    def get_faq_tag(cls, request):
        return request.query_params.get("tag")

    @classmethod
    def get_faq(cls, request):
        tag = cls.get_faq_tag(request)
        q = Q()
        if tag in FAQTags:
            q &= Q(tag=getattr(FAQTags, tag))
            return FrequentQuestion.objects.filter(q)
        else:
            return FrequentQuestion.objects.all()
