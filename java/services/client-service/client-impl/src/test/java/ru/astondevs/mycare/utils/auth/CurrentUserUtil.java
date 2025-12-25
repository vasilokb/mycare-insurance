package ru.astondevs.mycare.utils.auth;

import java.util.List;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.security.model.CurrentUser;

@UtilityClass
public class CurrentUserUtil {

    public static CurrentUser getValidCurrentUser() {

        return new CurrentUser(UUID.randomUUID(), UUID.randomUUID(), List.of("ROLE_TEST"));
    }
}
