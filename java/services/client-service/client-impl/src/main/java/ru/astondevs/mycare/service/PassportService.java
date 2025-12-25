package ru.astondevs.mycare.service;

import java.util.UUID;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;

public interface PassportService {
    void deletePassport(UUID passportId);

    PassportResponseDto addPassport(PassportRequestDto request);

    PassportResponseDto getByClientId(UUID clientId);
}
