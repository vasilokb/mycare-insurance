package ru.astondevs.mycare.service.impl;

import jakarta.transaction.Transactional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.exception.InvalidPassportException;
import ru.astondevs.mycare.mapper.PassportMapper;
import ru.astondevs.mycare.model.entity.Passport;
import ru.astondevs.mycare.repository.PassportRepository;
import ru.astondevs.mycare.service.PassportService;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.util.ConstantsUtil;

@Service
@RequiredArgsConstructor
public class PassportServiceImpl implements PassportService {

    private final PassportRepository passportRepository;
    private final PassportMapper passportMapper;

    @Override
    public void deletePassport(UUID passportId) {
        if (passportId == null) {
            throw new InvalidPassportException(ConstantsUtil.PASSPORT_INVALID_ID);
        }
        passportRepository.deleteById(passportId);
    }

    @Transactional
    @Override
    public PassportResponseDto addPassport(PassportRequestDto request) {
        if (request == null) {
            throw new InvalidPassportException(ConstantsUtil.PASSPORT_DATA_REQUIRED);
        }

        Passport passport = passportMapper.toEntity(request);
        Passport savedPassport = passportRepository.save(passport);
        return passportMapper.toDto(savedPassport);
    }
}
