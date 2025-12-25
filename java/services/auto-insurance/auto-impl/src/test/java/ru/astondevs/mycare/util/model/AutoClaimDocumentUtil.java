package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.AutoClaimDocument;
import ru.astondevs.mycare.util.ConstantUtil;

@UtilityClass
public class AutoClaimDocumentUtil {

    public AutoClaimDocument getFullValid() {
        return AutoClaimDocument.builder()
            .documentId(ConstantUtil.DOCUMENT_ID)
            .documentType(ConstantUtil.DOCUMENT_TYPE)
            .documentName(ConstantUtil.DOCUMENT_NAME)
            .documentUrl(ConstantUtil.DOCUMENT_URL)
            .uploadDate(ConstantUtil.DOCUMENT_UPLOAD_DATE)
            .build();
    }

    public AutoClaimDocument getWithClaim() {
        return AutoClaimDocument.builder()
            .claim(AutoInsuranceClaimUtil.getFullValid())
            .build();
    }

    public AutoClaimDocument getEmpty() {
        return AutoClaimDocument.builder()
            .build();
    }
}
