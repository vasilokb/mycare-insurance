package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.AutoProgram;
import ru.astondevs.mycare.util.ConstantUtil;

@UtilityClass
public class AutoProgramUtil {

    public AutoProgram getValid() {
        return AutoProgram.builder()
            .autoProgramId(ConstantUtil.AUTO_PROGRAM_ID)
            .trafficAccident(true)
            .autoTheft(true)
            .vandalism(true)
            .fire(true)
            .disaster(true)
            .fallingObjects(true)
            .animalCollision(true)
            .responsibility(true)
            .build();
    }
}
