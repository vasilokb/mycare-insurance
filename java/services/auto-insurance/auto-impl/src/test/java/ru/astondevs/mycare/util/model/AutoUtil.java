package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.Auto;
import ru.astondevs.mycare.util.ConstantUtil;

@UtilityClass
public class AutoUtil {

    public Auto getValid() {
        return Auto.builder()
            .autoId(ConstantUtil.AUTO_ID)
            .autoRegNumber(ConstantUtil.AUTO_REG_NUMBER)
            .registered(true)
            .registeredCity(ConstantUtil.REGISTERED_CITY)
            .pts(ConstantUtil.PTS)
            .vin(ConstantUtil.VIN)
            .category(ConstantUtil.CATEGORY)
            .brand(ConstantUtil.AUTO_BRAND)
            .model(ConstantUtil.AUTO_MODEL)
            .year(ConstantUtil.AUTO_YEAR)
            .modification(ConstantUtil.AUTO_MODIFICATION)
            .power(ConstantUtil.AUTO_POWER)
            .build();
    }
}
