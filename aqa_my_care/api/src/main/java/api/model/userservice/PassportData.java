package api.model.userservice;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PassportData {
    String series;
    String number;
    String validityDate;
    String issueDate;
    String department;
}