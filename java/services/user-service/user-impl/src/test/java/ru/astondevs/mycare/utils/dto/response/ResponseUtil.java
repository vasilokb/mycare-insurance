package ru.astondevs.mycare.utils.dto.response;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import java.net.URI;
import java.net.URISyntaxException;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class ResponseUtil {
    public Response getCreatedResponse() throws URISyntaxException {
        return Response.created(new URI("/" + ConstUtil.USER_ID)).build();
    }

    public Response getErrorResponse()  {
        return Response.status(Status.BAD_REQUEST).build();
    }

    public Response getErrorNotAuthorizeResponse()  {
        return Response.status(Status.UNAUTHORIZED).build();
    }
}
