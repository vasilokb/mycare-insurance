package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import static ru.astondevs.mycare.util.TextConst.CITY_PATTERN;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.text.MessageFormat;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.request.OfficeCreationRequestDto;
import ru.astondevs.mycare.dto.request.UpdateOfficeDto;
import ru.astondevs.mycare.dto.response.DeleteOfficeResponseDto;
import ru.astondevs.mycare.dto.response.OfficeCreationResponseDto;
import ru.astondevs.mycare.dto.response.OfficeDto;
import ru.astondevs.mycare.dto.response.OfficeInfoResponseDto;
import ru.astondevs.mycare.dto.response.OfficePhotoResponseDto;
import ru.astondevs.mycare.dto.response.UpdateOfficeResponseDto;
import ru.astondevs.mycare.exception.OfficeNotFoundException;
import ru.astondevs.mycare.exception.PhotoNotFoundException;
import ru.astondevs.mycare.mapper.OfficeMapper;
import ru.astondevs.mycare.model.entity.City;
import ru.astondevs.mycare.model.entity.Office;
import ru.astondevs.mycare.repository.InfoCityRepository;
import ru.astondevs.mycare.repository.InfoOfficeRepository;
import ru.astondevs.mycare.service.chain.office.creation.OfficeCreationChainPart;
import ru.astondevs.mycare.service.chain.office.creation.impl.CreatingOfficeChainPart;
import ru.astondevs.mycare.util.ConstUtil;
import ru.astondevs.mycare.util.ExceptionMessage;
import ru.astondevs.mycare.util.JsonObjectUtil;
import ru.astondevs.mycare.util.dto.request.OfficeCreationRequestDtoUtil;
import ru.astondevs.mycare.util.dto.response.OfficeCreationResponseDtoUtil;
import ru.astondevs.mycare.util.dto.response.OfficeInfoResponseDtoUtil;
import ru.astondevs.mycare.util.dto.response.OfficePhotoResponseDtoUtil;
import ru.astondevs.mycare.util.model.CityUtil;
import ru.astondevs.mycare.util.model.OfficeUtil;

@ExtendWith(MockitoExtension.class)
class InfoOfficeServiceTest {

    private static final UUID EXISTING_OFFICE_ID = ConstUtil.OFFICE_ID;
    private static final UUID NON_EXISTENT_OFFICE_ID = ConstUtil.NOT_VALID_OFFICE_ID;

    private static Validator validator;
    private static List<Office> initialListOffice;
    private static Office initialOffice;
    private static OfficeCreationRequestDto officeCreationRequestDto;
    private static OfficeCreationResponseDto expectedOfficeCreationResponseDto;
    private final static OfficePhotoResponseDto officePhotoResponseDto =
        OfficePhotoResponseDtoUtil.getValid();
    private final static OfficePhotoResponseDto emptyURLofficePhotoResponseDto =
        OfficePhotoResponseDtoUtil.getInvalid();

    @Mock
    private InfoOfficeRepository infoOfficeRepository;

    @Mock
    private OfficeMapper officeMapper;

    @Mock
    private InfoCityRepository infoCityRepository;

    @InjectMocks
    private InfoOfficeServiceImpl officeService;

    @Mock
    private List<OfficeCreationChainPart> officeCreationChainParts;

    @Mock
    private Iterator<OfficeCreationChainPart> officeCreationChainPartIterator;

    @InjectMocks
    private CreatingOfficeChainPart creatingOfficeChainPart;

    @BeforeAll
    static void setupValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @BeforeEach
    void setUp() {
        initialListOffice = List.of(OfficeUtil.getFullOfficeWithCity());
        initialOffice = OfficeUtil.getFullOfficeWithCity();
        officeCreationRequestDto = OfficeCreationRequestDtoUtil.getOfficeCreationRequestDto();
        expectedOfficeCreationResponseDto = OfficeCreationResponseDtoUtil.getValid();
    }

    @Test
    @DisplayName("Создание офиса должно вернуть DTO из тела запроса")
    void createOffice() {
        when(officeCreationChainParts.iterator()).thenReturn(officeCreationChainPartIterator);
        when(officeCreationChainPartIterator.hasNext()).thenReturn(true, false);
        when(officeCreationChainPartIterator.next()).thenReturn(creatingOfficeChainPart);
        when(infoOfficeRepository.save(any())).thenReturn(initialOffice);
        when(officeMapper.mapToEntity(officeCreationRequestDto)).thenReturn(initialOffice);

        OfficeCreationResponseDto responseDto = officeService.createOffice(
            officeCreationRequestDto);

        assertEquals(expectedOfficeCreationResponseDto, responseDto);
        verify(infoOfficeRepository).save(any());
        verify(officeMapper).mapToEntity(officeCreationRequestDto);
    }

    @Test
    @DisplayName("Получение всех офисов возвращает DTO")
    void getAllOfficeTest() {
        when(infoOfficeRepository.findAll()).thenReturn(initialListOffice);
        when(officeMapper.toOfficeInfoDto(initialOffice)).thenReturn(
            OfficeInfoResponseDtoUtil.getValid());

        List<OfficeInfoResponseDto> allOffices = officeService.getAllOffices();

        assertEquals(1, allOffices.size());
        verify(infoOfficeRepository).findAll();
        verify(officeMapper).toOfficeInfoDto(initialOffice);
    }

    @Test
    @DisplayName("Получение всех офисов выбрасывает OfficeNotFoundException при пустом списке")
    void getAllOfficeNotExist() {
        when(infoOfficeRepository.findAll()).thenReturn(Collections.emptyList());

        OfficeNotFoundException exception = assertThrows(OfficeNotFoundException.class,
            officeService::getAllOffices);
        assertEquals(ExceptionMessage.OFFICES_NOT_FOUND, exception.getMessage());
        verify(infoOfficeRepository).findAll();
    }

    @Test
    @DisplayName("Возвращает список офисов в городе")
    void findByCityIgnoreCase_shouldReturnOffices() {
        String cityName = "Москва";
        Office office = OfficeUtil.getOffice();
        OfficeDto officeDto = new OfficeDto(
            office.getOfficeId(), office.getOfficeName(), CityUtil.getCity().getCityId(),
            office.getStreet(), office.getHouseNumber(), office.getBuildNumber(),
            office.getApartmentNumber(),
            office.getPhoneNumber(), office.getEmail(), office.getGeoLat(), office.getGeoLon(),
            office.getStartTimeWeekday(), office.getEndTimeWeekday(), office.getWorkDays()
        );
        when(infoOfficeRepository.findByCityNameIgnoreCase(cityName)).thenReturn(List.of(office));
        when(officeMapper.toDtoList(List.of(office))).thenReturn(List.of(officeDto));

        List<OfficeDto> result = officeService.findByCityIgnoreCase(cityName);

        assertEquals(1, result.size());
        assertEquals(officeDto, result.get(0));
        verify(infoOfficeRepository).findByCityNameIgnoreCase(cityName);
        verify(officeMapper).toDtoList(List.of(office));
    }

    @Test
    @DisplayName("Возбуждает OfficeNotFoundException, если в городе нет офисов")
    void findByCityIgnoreCase_shouldThrowException() {
        String cityName = "Воронеж";
        when(infoOfficeRepository.findByCityNameIgnoreCase(cityName)).thenReturn(
            Collections.emptyList());

        assertThrows(OfficeNotFoundException.class,
            () -> officeService.findByCityIgnoreCase(cityName));
    }

    private record DummyRequest(
        @NotNull(message = "Поле не должно быть null")
        @Pattern(
            regexp = CITY_PATTERN,
            message = "Название города должно содержать только кириллицу, цифры, пробелы и дефисы, не начинаться и не заканчиваться ими"
        )
        String city
    ) {

    }

    @Test
    @DisplayName("Город с латиницей не проходит валидацию")
    void latinCityNameShouldFail() {
        DummyRequest request = new DummyRequest("London");

        Set<ConstraintViolation<DummyRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Город с недопустимыми символами не проходит валидацию")
    void cityWithSymbolsShouldFail() {
        DummyRequest request = new DummyRequest("Москва!");

        Set<ConstraintViolation<DummyRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty(), "Ожидалась ошибка валидации для недопустимых символов");
    }

    @Test
    @DisplayName("Null и пустая строка не проходят валидацию")
    void nullAndBlankShouldFail() {
        DummyRequest nullRequest = new DummyRequest(null);
        DummyRequest blankRequest = new DummyRequest("   ");

        Set<ConstraintViolation<DummyRequest>> nullViolations = validator.validate(nullRequest);
        Set<ConstraintViolation<DummyRequest>> blankViolations = validator.validate(blankRequest);

        assertFalse(nullViolations.isEmpty(), "Ожидалась ошибка для null");
        assertFalse(blankViolations.isEmpty(), "Ожидалась ошибка для пустой строки");
    }

    @Test
    @DisplayName("Валидные названия города проходят валидацию")
    void validCityNamesShouldPass() {
        List<String> validCities = List.of("Москва", "Нижний Новгород", "Йошкар-Ола", "Тверь 123");

        for (String city : validCities) {
            Set<ConstraintViolation<DummyRequest>> violations = validator.validate(
                new DummyRequest(city));

            assertTrue(violations.isEmpty(), "Город должен быть валиден: " + city);
        }
    }

    @Test
    @DisplayName("Город с лишними пробелами не проходит валидацию")
    void cityWithExtraSpacesShouldFail() {
        DummyRequest request = new DummyRequest("  Нижний   Новгород ");

        Set<ConstraintViolation<DummyRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty(), "Ожидалась ошибка из-за лишних пробелов");
    }

    @Test
    @DisplayName("Город с дефисом в начале или конце не проходит валидацию")
    void cityWithLeadingOrTrailingDashShouldFail() {
        List<String> invalidCities = List.of("-Москва", "Москва-", "--Москва", "Москва--Тверь");

        for (String city : invalidCities) {
            Set<ConstraintViolation<DummyRequest>> violations = validator.validate(
                new DummyRequest(city));

            assertFalse(violations.isEmpty(), "Ожидалась ошибка для города: " + city);
        }
    }

    @Test
    @DisplayName("Обновление офиса возвращает ID обновленного офиса")
    void updateOffice_whenOfficeExists_shouldReturnOfficeId() {
        UUID officeId = UUID.randomUUID();
        UpdateOfficeDto officeDto = JsonObjectUtil.getObject("office.json", UpdateOfficeDto.class);
        Office existingOffice = new Office();
        Office updatedOffice = new Office();
        updatedOffice.setOfficeId(officeId);
        City updatedCity = new City();

        when(infoOfficeRepository.findById(officeId)).thenReturn(Optional.of(existingOffice));
        when(officeMapper.updateOfficeDtoToOffice(officeDto, existingOffice)).thenReturn(
            updatedOffice);
        when(officeMapper.updateCityDtoToCity(any())).thenReturn(updatedCity);
        when(infoCityRepository.save(updatedCity)).thenReturn(updatedCity);
        when(infoOfficeRepository.save(updatedOffice)).thenReturn(updatedOffice);

        UpdateOfficeResponseDto response = officeService.updateOffice(officeId, officeDto);

        assertNotNull(response);
        assertEquals(officeId, response.officeId());
        verify(infoOfficeRepository).findById(officeId);
        verify(officeMapper).updateOfficeDtoToOffice(officeDto, existingOffice);
        verify(infoCityRepository).save(updatedCity);
        verify(infoOfficeRepository).save(updatedOffice);
    }

    @Test
    @DisplayName("Обновление офиса выбрасывает OfficeNotFoundException при отсутствии офиса")
    void updateOffice_whenOfficeNotFound_shouldThrowException() {
        UUID officeId = UUID.randomUUID();
        UpdateOfficeDto officeDto = JsonObjectUtil.getObject("office.json", UpdateOfficeDto.class);
        when(infoOfficeRepository.findById(officeId)).thenReturn(Optional.empty());

        assertThrows(OfficeNotFoundException.class,
            () -> officeService.updateOffice(officeId, officeDto));
        verify(infoOfficeRepository).findById(officeId);
        verifyNoMoreInteractions(infoOfficeRepository, officeMapper, infoCityRepository);
    }

    @Test
    @DisplayName("getOfficeById Получение офиса по ID возвращает DTO")
    void getOfficeByIdTest() {
        when(infoOfficeRepository.findById(EXISTING_OFFICE_ID)).thenReturn(
            Optional.of(initialOffice));
        when(officeMapper.toOfficeInfoDto(initialOffice)).thenReturn(
            OfficeInfoResponseDtoUtil.getValid());

        OfficeInfoResponseDto result = officeService.getOfficeById(EXISTING_OFFICE_ID);

        assertEquals(OfficeInfoResponseDtoUtil.getValid(), result);
        verify(infoOfficeRepository).findById(EXISTING_OFFICE_ID);
        verify(officeMapper).toOfficeInfoDto(initialOffice);
    }

    @Test
    @DisplayName("getOfficeById Выбрасывает OfficeNotFoundException если офис не найден по ID")
    void getOfficeByIdShouldThrowOfficeNotFoundExceptionWhenOfficeNotFoundById() {
        when(infoOfficeRepository.findById(NON_EXISTENT_OFFICE_ID)).thenReturn(Optional.empty());

        OfficeNotFoundException officeNotFoundException = assertThrows(
            OfficeNotFoundException.class,
            () -> officeService.getOfficeById(NON_EXISTENT_OFFICE_ID));

        assertEquals(
            MessageFormat.format(ExceptionMessage.EXCEPTION_MESSAGE_PATTERN,
                ExceptionMessage.OFFICE_NOT_FOUND_BY_ID,
                NON_EXISTENT_OFFICE_ID), officeNotFoundException.getMessage());
    }

    @Test
    @DisplayName("getOfficePhotoById Выбрасывает OfficeNotFoundException если офис не найден по ID")
    void getOfficePhotoByIdShouldThrowOfficeNotFoundExceptionWhenOfficeNotFoundById() {
        when(infoOfficeRepository.findById(NON_EXISTENT_OFFICE_ID)).thenReturn(Optional.empty());

        OfficeNotFoundException officeNotFoundException = assertThrows(
            OfficeNotFoundException.class,
            () -> officeService.getOfficePhotoById(NON_EXISTENT_OFFICE_ID));

        assertEquals(
            MessageFormat.format(ExceptionMessage.EXCEPTION_MESSAGE_PATTERN,
                ExceptionMessage.OFFICE_NOT_FOUND_BY_ID,
                NON_EXISTENT_OFFICE_ID), officeNotFoundException.getMessage());
    }

    @Test
    @DisplayName("getOfficePhotoById Выбрасывает PhotoNotFoundException если нет ссылки в DTO")
    void getOfficePhotoByIdShouldThrowPhotoNotFoundExceptionWhenPhotoUrlNotFoundById() {
        when(infoOfficeRepository.findById(EXISTING_OFFICE_ID)).thenReturn(
            Optional.of(initialOffice));
        when(officeMapper.toOfficePhotoResponseDto(initialOffice)).thenReturn(
            emptyURLofficePhotoResponseDto);

        PhotoNotFoundException photoNotFoundException = assertThrows(
            PhotoNotFoundException.class,
            () -> officeService.getOfficePhotoById(EXISTING_OFFICE_ID));

        assertEquals(
            MessageFormat.format(ExceptionMessage.EXCEPTION_MESSAGE_PATTERN,
                ExceptionMessage.OFFICE_PHOTO_NOT_FOUND,
                EXISTING_OFFICE_ID), photoNotFoundException.getMessage());

        verify(infoOfficeRepository).findById(EXISTING_OFFICE_ID);

        verify(officeMapper).toOfficePhotoResponseDto(initialOffice);

        verifyNoMoreInteractions(infoOfficeRepository, officeMapper);
    }

    @Test
    @DisplayName("getOfficePhotoById возвращает OfficePhotoResponseDto если все в порядке")
    void getOfficePhotoByIdShouldReturnOfficePhotoResponseDtoWhenOfficeFoundAndPhotoUrlNotNull() {
        when(infoOfficeRepository.findById(EXISTING_OFFICE_ID)).thenReturn(
            Optional.of(initialOffice));
        when(officeMapper.toOfficePhotoResponseDto(initialOffice)).thenReturn(
            officePhotoResponseDto);

        OfficePhotoResponseDto result = officeService.getOfficePhotoById(EXISTING_OFFICE_ID);
        assertEquals(officePhotoResponseDto.photoUrl(), result.photoUrl());

        verify(infoOfficeRepository).findById(EXISTING_OFFICE_ID);

        verify(officeMapper).toOfficePhotoResponseDto(initialOffice);

        verifyNoMoreInteractions(infoOfficeRepository, officeMapper);
    }

    @Test
    @DisplayName("deleteOfficeById выбрасывает OfficeNotFoundException если офис не найден по ID")
    void deleteOfficeByIdShouldThrowOfficeNotFoundExceptionWhenOfficeNotFoundById() {
        when(infoOfficeRepository.findById(NON_EXISTENT_OFFICE_ID)).thenReturn(Optional.empty());

        OfficeNotFoundException officeNotFoundException = assertThrows(
            OfficeNotFoundException.class,
            () -> officeService.deleteOfficeById(String.valueOf(NON_EXISTENT_OFFICE_ID)));

        assertEquals(
            MessageFormat.format(ExceptionMessage.EXCEPTION_MESSAGE_PATTERN,
                ExceptionMessage.OFFICE_NOT_FOUND_BY_ID,
                NON_EXISTENT_OFFICE_ID), officeNotFoundException.getMessage()
        );

        verify(infoOfficeRepository).findById(NON_EXISTENT_OFFICE_ID);

        verifyNoMoreInteractions(infoOfficeRepository);
    }

    @Test
    @DisplayName("deleteOfficeById возвращает DeleteOfficeResponseDto если все в порядке")
    void deleteOfficeByIdShouldShouldReturnDeleteOfficeResponseDtoWhenOfficeFoundById() {
        when(infoOfficeRepository.findById(EXISTING_OFFICE_ID)).thenReturn(
            Optional.of(initialOffice));

        DeleteOfficeResponseDto result = officeService.deleteOfficeById(
            EXISTING_OFFICE_ID.toString());

        assertEquals(EXISTING_OFFICE_ID, result.officeId());

        assertEquals(ConstUtil.SUCCESSFUL_OFFICE_DELETE_MESSAGE, result.message());

        verify(infoOfficeRepository).findById(EXISTING_OFFICE_ID);

        verify(infoOfficeRepository).deleteById(EXISTING_OFFICE_ID);

        verifyNoMoreInteractions(infoOfficeRepository);
    }


}
