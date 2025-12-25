package api.model.userservice.authority;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Authority {

    @Builder.Default
    private String individualId = "e56b8b84-09b5-4ab4-9632-b6fca3f6cba5";
    @Builder.Default
    private String position = "Слесарь";
    @Builder.Default
    private String type = "Устав";
    @Builder.Default
    private String startDate = "2017-05-31";
    @Builder.Default
    private String expirationDate = "2030-05-31";
    @Builder.Default
    private String number = "147854965";
}
