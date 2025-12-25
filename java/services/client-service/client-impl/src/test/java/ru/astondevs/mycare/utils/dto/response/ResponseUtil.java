package ru.astondevs.mycare.utils.dto.response;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import java.net.URI;
import java.net.URISyntaxException;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class ResponseUtil {
    public static Response getCreatedResponse() throws URISyntaxException {
        return Response.created(new URI("/" + ConstUtil.TEST_CLIENT_ID)).build();
    }

    public static Response getErrorResponse()  {
        return Response.status(Status.BAD_REQUEST).build();
    }

    public static Response getErrorNotAuthorizeResponse()  {
        return Response.status(Status.UNAUTHORIZED).build();
    }
}
