package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.Contact;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class ContactUtil {

    public Contact getContact() {
        return new Contact(
            ConstUtil.CONTACT_ID,
            ConstUtil.CONTACT_FIRST_NAME,
            ConstUtil.CONTACT_LAST_NAME,
            ConstUtil.CONTACT_EMAIL,
            ConstUtil.CONTACT_PHONE,
            ConstUtil.CONTACT_TELEGRAM
        );
    }
}
