package ru.astondevs.mycare.utils.dto;

import java.time.LocalDateTime;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.BlockContext;
import ru.astondevs.mycare.model.entity.User;
import ru.astondevs.mycare.model.enums.BlockingPeriod;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class BlockContextUtil {

    public static Result createUserWithContext(LocalDateTime blockTime) {
    User user = new User();
        user.setId(ConstUtil.USER_ID);
        user.setBlockTime(blockTime);

    BlockContext ctx = BlockContext.builder()
        .userId(user.getId())
        .period(BlockingPeriod.MONTH)
        .user(user)
        .build();

        return new Result(user, ctx);
}

public record Result(User user, BlockContext context) {}

}
