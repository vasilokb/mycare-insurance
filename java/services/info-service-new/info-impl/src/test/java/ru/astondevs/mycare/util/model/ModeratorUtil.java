package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.Moderator;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class ModeratorUtil {
    public Moderator getModerator() {
        return new Moderator(ConstUtil.INSURANCE_SPECIALIST_ID, ConstUtil.USER_ID);
    }
}
