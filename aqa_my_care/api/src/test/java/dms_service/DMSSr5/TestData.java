package dms_service.DMSSr5;

public class TestData {
    public static NewPaymentRequest validRequest() {
        return new NewPaymentRequest(
                "243e6d6e-9689-4ab5-a8d9-0e3d8440bd08",
                "ef874c9f-99b1-4672-8d2d-02d5ea974c27",
                "PENDING",
                "CLINIC_DETAILS",
                "attachment-1",
                88000.21
        );
    }


    public static NewPaymentRequest withNullAgreementId() {
        NewPaymentRequest request = validRequest();
        request.setDmsAgreementId(null);
        return request;
    }


    public static NewPaymentRequest withEmptyCompanyId() {
        NewPaymentRequest request = validRequest();
        request.setCompanyId("");
        return request;
    }


    public static NewPaymentRequest withInvalidStatus() {
        NewPaymentRequest request = validRequest();
        request.setStatus("INVALID_STATUS");
        return request;
    }


    public static NewPaymentRequest withNullPaymentMethod() {
        NewPaymentRequest request = validRequest();
        request.setPaymentMethod(null);
        return request;
    }


    public static NewPaymentRequest withNullAttachments() {
        NewPaymentRequest request = validRequest();
        request.setAttachments(null);
        return request;
    }


    public static NewPaymentRequest withNegativeAmount() {
        NewPaymentRequest request = validRequest();
        request.setClaimAmountDms(-1000.0);
        return request;
    }


    public static NewPaymentRequest withNullAmount() {
        NewPaymentRequest request = validRequest();
        request.setClaimAmountDms(0.00);
        return request;
    }
}
