from rest_framework.generics import ListAPIView, RetrieveAPIView

from .models import InfoDocument
from .serializers import DocumentSerializer, QuestionSerializer
from .services.faq_service import FAQService


class FAQListAPIView(ListAPIView):
    """
    Displaying a list of faq by the passed tag
    """

    serializer_class = QuestionSerializer

    def get_queryset(self):
        return FAQService.get_faq(self.request)


class InfoDocumentListAPIView(RetrieveAPIView):
    """
    Displaying a company document link
    """

    queryset = InfoDocument.objects.all()
    serializer_class = DocumentSerializer
    lookup_field = "name"
