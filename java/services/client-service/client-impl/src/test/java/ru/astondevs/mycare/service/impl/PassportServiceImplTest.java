package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.exception.InvalidPassportException;
import ru.astondevs.mycare.mapper.PassportMapper;
import ru.astondevs.mycare.model.entity.Passport;
import ru.astondevs.mycare.repository.PassportRepository;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.dto.models.PassportUtil;
import ru.astondevs.mycare.utils.dto.request.PassportRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.response.PassportResponseDtoUtil;

@ExtendWith(MockitoExtension.class)
@DisplayName("Тестирование PassportServiceImpl")
class PassportServiceImplTest {

    @InjectMocks
    private PassportServiceImpl passportService;

    @Mock
    private PassportMapper passportMapper;

    @Mock
    private PassportRepository passportRepository;

    @Nested
    @DisplayName("Тесты для deletePassport")
    class DeletePassportTests {

        @Test
        @DisplayName("Тест удаления паспорта: успешное удаление паспорта")
        void deletePassport_shouldDeletePassport() {
            UUID passportId = ConstUtil.PASSPORT_ID;

            passportService.deletePassport(passportId);

            verify(passportRepository, times(1)).deleteById(passportId);
        }

        @Test
        @DisplayName("Тест удаление паспорта: ошибка, если id не валиден")
        void deletePassport_whenIdIsNull_shouldThrowException() {
            InvalidPassportException applicationException = assertThrows(InvalidPassportException.class,
                () ->
                    passportService.deletePassport(null));

            assertEquals(ConstUtil.PASSPORT_ID_ERROR, applicationException.getMessage());
            assertEquals(HttpStatus.BAD_REQUEST, applicationException.getStatus());
            verify(passportRepository, never()).deleteById(any());
        }

        @Test
        @DisplayName("Тест удаления несуществующего паспорта")
        void deletePassport_whenPassportNotExists_shouldNotThrow() {
            UUID passportId = ConstUtil.PASSPORT_ID;
            doNothing().when(passportRepository).deleteById(passportId);

            assertDoesNotThrow(() -> passportService.deletePassport(passportId));
            verify(passportRepository, times(1)).deleteById(passportId);
        }
    }

    @Nested
    @DisplayName("Тесты для addPassport")
    class AddPassportTests {

        private final PassportRequestDto validRequest = PassportRequestDtoUtil.getValidDto();
        private final Passport validPassport = PassportUtil.getValidPassport();
        private final PassportResponseDto validResponse = PassportResponseDtoUtil.getValidDto();

        @Test
        @DisplayName("Тест добавления паспорта: успешное добавление паспорта")
        void addPassport_shouldAddPassport() {
            when(passportMapper.fromRequestToEntity(validRequest)).thenReturn(validPassport);
            when(passportRepository.save(validPassport)).thenReturn(validPassport);
            when(passportMapper.toDto(validPassport)).thenReturn(validResponse);

            PassportResponseDto responseDto = passportService.addPassport(validRequest);

            assertNotNull(responseDto);
            assertEquals(validRequest.department(), responseDto.department());
            verify(passportRepository, times(1)).save(validPassport);
        }

        @Test
        @DisplayName("Тест добавления паспорта: ошибка при null DTO")
        void addPassport_whenDtoIsNull_shouldThrowException() {
            InvalidPassportException exception = assertThrows(InvalidPassportException.class,
                () -> passportService.addPassport(null));

            assertEquals("Passport data is required", exception.getMessage());
            assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
            verify(passportRepository, never()).save(any());
        }

        @Test
        @DisplayName("Тест проверки корректности маппинга при добавлении")
        void addPassport_shouldMapCorrectly() {
            when(passportMapper.fromRequestToEntity(validRequest)).thenReturn(validPassport);
            when(passportMapper.toDto(validPassport)).thenReturn(validResponse);
            when(passportRepository.save(validPassport)).thenReturn(validPassport);

            PassportResponseDto response = passportService.addPassport(validRequest);

            assertEquals(validResponse, response);
            verify(passportMapper).fromRequestToEntity(validRequest);
            verify(passportMapper).toDto(validPassport);
        }
    }
}
