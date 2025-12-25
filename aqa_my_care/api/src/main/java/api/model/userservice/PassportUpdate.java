package api.model.userservice;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class PassportUpdate {
    UUID individualId;
    PassportData passports;
}