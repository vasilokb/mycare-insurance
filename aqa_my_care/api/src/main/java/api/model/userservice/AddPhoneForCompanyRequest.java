package api.model.userservice;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class AddPhoneForCompanyRequest {

    private String type;
    private String phone;

    public void setType(String s) {

    }
}