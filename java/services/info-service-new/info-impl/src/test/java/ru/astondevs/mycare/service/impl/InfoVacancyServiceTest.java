package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import ru.astondevs.mycare.dto.request.CreateVacancyDtoRequest;
import ru.astondevs.mycare.dto.request.DeleteVacanciesDtoRequest;
import ru.astondevs.mycare.dto.request.UpdateVacancyRequestDto;
import ru.astondevs.mycare.dto.request.UpdateVacancyStatusRequestDto;
import ru.astondevs.mycare.dto.request.UpdateVacancyToContactRequestDto;
import ru.astondevs.mycare.dto.request.UpdateVacancyToOfficeRequestDto;
import ru.astondevs.mycare.dto.response.CreateVacancyDtoResponse;
import ru.astondevs.mycare.dto.response.DeleteVacanciesDtoResponse;
import ru.astondevs.mycare.dto.response.DetailedVacancyResponseDto;
import ru.astondevs.mycare.dto.response.UpdateVacancyResponseDto;
import ru.astondevs.mycare.dto.response.VacancyGetResponseDto;
import ru.astondevs.mycare.dto.response.VacancyListGetResponseDto;
import ru.astondevs.mycare.exception.ApplicationException;
import ru.astondevs.mycare.exception.ContactNotFoundException;
import ru.astondevs.mycare.exception.OfficeNotFoundException;
import ru.astondevs.mycare.exception.VacancyNotFoundException;
import ru.astondevs.mycare.mapper.ContactMapper;
import ru.astondevs.mycare.mapper.VacancyMapper;
import ru.astondevs.mycare.model.entity.Contact;
import ru.astondevs.mycare.model.entity.Office;
import ru.astondevs.mycare.model.entity.Vacancy;
import ru.astondevs.mycare.model.enums.VacancyStatus;
import ru.astondevs.mycare.repository.InfoContactRepository;
import ru.astondevs.mycare.repository.InfoOfficeRepository;
import ru.astondevs.mycare.repository.InfoVacancyRepository;
import ru.astondevs.mycare.repository.OutboxEventRepository;
import ru.astondevs.mycare.service.MapperService;
import ru.astondevs.mycare.util.ConstUtil;
import ru.astondevs.mycare.util.ExceptionMessage;
import ru.astondevs.mycare.util.dto.request.CreateVacancyDtoRequestUtil;
import ru.astondevs.mycare.util.dto.request.UpdateVacancyStatusRequestDtoUtil;
import ru.astondevs.mycare.util.dto.request.UpdateVacancyToContactRequestDtoUtil;
import ru.astondevs.mycare.util.dto.request.UpdateVacancyToOfficeRequestDtoUtil;
import ru.astondevs.mycare.util.dto.response.DetailedVacancyResponseDtoUtil;
import ru.astondevs.mycare.util.model.ContactUtil;
import ru.astondevs.mycare.util.model.OfficeUtil;
import ru.astondevs.mycare.util.model.VacancyUtil;

@ExtendWith(MockitoExtension.class)
class InfoVacancyServiceTest {

    private final CreateVacancyDtoRequest vacancyDtoRequest = CreateVacancyDtoRequestUtil.getCreateVacancyDtoRequest();
    private final Contact contact = ContactUtil.getContact();
    private final Office office = OfficeUtil.getFullOfficeWithCity();
    private final Vacancy vacancy = VacancyUtil.getVacancy();
    private final UUID notValidId = UUID.randomUUID();
    private final UUID validId = UUID.randomUUID();
    private final UpdateVacancyToOfficeRequestDto updateVacancyToOfficeRequestDto =
        UpdateVacancyToOfficeRequestDtoUtil.getUpdateVacancyToOfficeRequestDto();
    private final UpdateVacancyToContactRequestDto updateVacancyToContactRequestDto =
        UpdateVacancyToContactRequestDtoUtil.getUpdateVacancyToContactRequestDto();
    private final DetailedVacancyResponseDto detailedVacancyResponseDto =
        DetailedVacancyResponseDtoUtil.getValid();
    private final UpdateVacancyStatusRequestDto updateVacancyStatusRequestDto =
        UpdateVacancyStatusRequestDtoUtil.getUpdateVacancyStatusRequestDto();

    @Mock
    private InfoVacancyRepository vacancyRepository;
    @Mock
    private InfoContactRepository contactRepository;
    @Mock
    private InfoOfficeRepository officeRepository;
    @Mock
    private OutboxEventRepository outboxEventRepository;
    @Mock
    private MapperService mapperService;
    @Mock
    private VacancyMapper vacancyMapper;
    @Mock
    private ContactMapper contactMapper;

    @InjectMocks
    private InfoVacancyServiceImpl vacancyService;

    @Test
    void getVacancies_ShouldReturnList_WhenVacancyFound() {
        VacancyGetResponseDto response = mock(VacancyGetResponseDto.class);
        when(vacancyRepository.findByIsActiveTrue()).thenReturn(Collections.singletonList(vacancy));
        when(vacancyMapper.toVacancyGetResponseDto(vacancy)).thenReturn(response);

        List<VacancyGetResponseDto> result = vacancyService.getVacancies();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(response, result.get(0));
        verify(vacancyRepository).findByIsActiveTrue();
        verify(vacancyMapper).toVacancyGetResponseDto(vacancy);
    }

    @Test
    void getVacancies_ShouldThrowNotFoundException_WhenVacancyNotFound() {
        when(vacancyRepository.findByIsActiveTrue()).thenReturn(Collections.emptyList());

        VacancyNotFoundException exception = assertThrows(VacancyNotFoundException.class,
            () -> vacancyService.getVacancies());

        assertEquals(ExceptionMessage.VACANCIES_NOT_FOUND, exception.getMessage());
        verify(vacancyRepository).findByIsActiveTrue();
    }

    @Test
    void createVacancy_shouldSaveVacancyAndReturnDto() {
        CreateVacancyDtoResponse expectedResponse = new CreateVacancyDtoResponse(
            ConstUtil.VACANCY_ID);
        when(
            contactMapper.toContactFromCreateContactDto(vacancyDtoRequest.contactDto())).thenReturn(
            contact);
        when(contactRepository.save(contact)).thenReturn(contact);
        when(officeRepository.findById(vacancyDtoRequest.officeId())).thenReturn(
            Optional.of(office));
        when(vacancyMapper.toVacancyFromCreateVacancyDto(vacancyDtoRequest)).thenReturn(vacancy);
        when(vacancyRepository.save(vacancy)).thenReturn(vacancy);
        when(vacancyMapper.toCreateVacancyDtoFromVacancy(any(Vacancy.class))).thenReturn(
            expectedResponse);

        CreateVacancyDtoResponse actualResponse = vacancyService.createVacancy(vacancyDtoRequest);

        assertEquals(expectedResponse, actualResponse);
        verify(contactRepository).save(contact);
        verify(officeRepository).findById(ConstUtil.OFFICE_ID);
        verify(vacancyRepository).save(vacancy);
        verify(vacancyMapper).toCreateVacancyDtoFromVacancy(vacancy);
    }

    @Test
    void createVacancy_whenNotFoundOffice_shouldReturnNotFound() {
        when(
            contactMapper.toContactFromCreateContactDto(vacancyDtoRequest.contactDto())).thenReturn(
            contact);
        when(contactRepository.save(contact)).thenReturn(contact);

        OfficeNotFoundException exception = assertThrows(OfficeNotFoundException.class,
            () -> vacancyService.createVacancy(vacancyDtoRequest));

        assertEquals(ExceptionMessage.OFFICE_NOT_FOUND_BY_ID + ": "
                     + vacancyDtoRequest.officeId(), exception.getMessage());
        verify(contactRepository).save(contact);
        verify(officeRepository).findById(ConstUtil.OFFICE_ID);
        verify(vacancyRepository, never()).save(vacancy);
    }

    @Test
    void deleteVacancies_allVacanciesFound_successfullyDeleted() {
        UUID id1 = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        List<UUID> idsToDelete = List.of(id1, id2);
        Vacancy vacancyFirst = VacancyUtil.getVacancy();
        vacancyFirst.setVacancyId(id1);
        Vacancy vacancySecond = VacancyUtil.getVacancy();
        vacancySecond.setVacancyId(id2);
        DeleteVacanciesDtoRequest request = new DeleteVacanciesDtoRequest(idsToDelete);
        when(vacancyRepository.findAllById(idsToDelete)).thenReturn(
            List.of(vacancyFirst, vacancySecond));

        DeleteVacanciesDtoResponse response = vacancyService.deleteVacancies(request);

        assertEquals(new ArrayList<>(idsToDelete), new ArrayList<>(response.uuids()));
        verify(vacancyRepository).findAllById(idsToDelete);
        verify(vacancyRepository).deleteAllByIdInBatch(idsToDelete);
    }

    @Test
    void deleteVacancies_whenNotFound_shouldReturnNotFound() {
        List<UUID> idsToDelete = List.of(UUID.randomUUID());
        DeleteVacanciesDtoRequest request = new DeleteVacanciesDtoRequest(idsToDelete);
        when(vacancyRepository.findAllById(idsToDelete)).thenReturn(List.of());

        ApplicationException exception = assertThrows(ApplicationException.class,
            () -> vacancyService.deleteVacancies(request));

        assertEquals(ExceptionMessage.VACANCIES_UNDELETED, exception.getMessage());
        verify(vacancyRepository).findAllById(idsToDelete);
        verify(vacancyRepository, never()).deleteAllByIdInBatch(idsToDelete);
    }

    @Test
    void deleteVacancy_whenVacancyExists_shouldDeleteVacancy() {
        when(vacancyRepository.existsById(ConstUtil.VACANCY_ID)).thenReturn(true);

        vacancyService.deleteVacancy(ConstUtil.VACANCY_ID);

        verify(vacancyRepository).deleteById(ConstUtil.VACANCY_ID);
    }

    @Test
    void deleteVacancy_whenVacancyDoesNotExist_shouldThrowException() {
        when(vacancyRepository.existsById(ConstUtil.VACANCY_ID)).thenReturn(false);

        VacancyNotFoundException exception = assertThrows(VacancyNotFoundException.class,
            () -> vacancyService.deleteVacancy(ConstUtil.VACANCY_ID));

        assertEquals(ExceptionMessage.VACANCY_NOT_FOUND + ": " + ConstUtil.VACANCY_ID,
            exception.getMessage());
        verify(vacancyRepository, never()).deleteById(ConstUtil.VACANCY_ID);
    }

    @Test
    void updateVacancy_vacancyNotFound() {
        UpdateVacancyRequestDto dto = mock(UpdateVacancyRequestDto.class);
        when(vacancyRepository.findById(ConstUtil.VACANCY_ID)).thenReturn(Optional.empty());

        VacancyNotFoundException exception = assertThrows(VacancyNotFoundException.class,
            () -> vacancyService.updateVacancy(ConstUtil.VACANCY_ID, dto));

        assertEquals(ExceptionMessage.VACANCY_NOT_FOUND + ": " + ConstUtil.VACANCY_ID,
            exception.getMessage());
        verify(outboxEventRepository, never()).save(any());
    }

    @Test
    void updateVacancy_success() {
        UpdateVacancyRequestDto dto = mock(UpdateVacancyRequestDto.class);
        when(vacancyRepository.findById(vacancy.getVacancyId())).thenReturn(Optional.of(vacancy));
        doNothing().when(vacancyMapper).updateVacancyDtoToVacancy(dto, vacancy);
        when(vacancyRepository.save(vacancy)).thenReturn(vacancy);

        UpdateVacancyResponseDto response = vacancyService.updateVacancy(vacancy.getVacancyId(),
            dto);

        assertEquals(vacancy.getVacancyId(), response.vacancyId());
        verify(vacancyMapper).updateVacancyDtoToVacancy(dto, vacancy);
        verify(vacancyRepository, times(2)).save(vacancy);
        verify(mapperService).mapPayload(any(), eq(UpdateVacancyResponseDto.class));
        verify(outboxEventRepository).save(any());
    }

    @Test
    void updateVacancy_withUpdateOffice() {
        UpdateVacancyRequestDto dto = mock(UpdateVacancyRequestDto.class);
        when(vacancyRepository.findById(vacancy.getVacancyId())).thenReturn(Optional.of(vacancy));
        doNothing().when(vacancyMapper).updateVacancyDtoToVacancy(dto, vacancy);
        when(vacancyRepository.save(vacancy)).thenReturn(vacancy);
        when(dto.updateVacancyToOfficeRequestDto()).thenReturn(updateVacancyToOfficeRequestDto);
        when(officeRepository.findById(office.getOfficeId())).thenReturn(Optional.of(office));

        UpdateVacancyResponseDto response = vacancyService.updateVacancy(vacancy.getVacancyId(),
            dto);

        assertEquals(vacancy.getVacancyId(), response.vacancyId());
        verify(officeRepository).save(office);
        verify(outboxEventRepository).save(any());
    }

    @Test
    void updateVacancy_withUpdateOfficeNotFound_shouldReturnNotFound() {
        UpdateVacancyRequestDto dto = mock(UpdateVacancyRequestDto.class);
        when(vacancyRepository.findById(vacancy.getVacancyId())).thenReturn(Optional.of(vacancy));
        doNothing().when(vacancyMapper).updateVacancyDtoToVacancy(dto, vacancy);
        when(vacancyRepository.save(vacancy)).thenReturn(vacancy);
        when(dto.updateVacancyToOfficeRequestDto()).thenReturn(updateVacancyToOfficeRequestDto);

        OfficeNotFoundException exception = assertThrows(OfficeNotFoundException.class,
            () -> vacancyService.updateVacancy(vacancy.getVacancyId(), dto));

        assertEquals(
            ExceptionMessage.OFFICE_NOT_FOUND_BY_ID + ": "
            + vacancy.getOffice().getOfficeId(), exception.getMessage());
        verify(officeRepository, never()).save(any());
        verify(outboxEventRepository, never()).save(any());
    }

    @Test
    void updateVacancy_withUpdateContact() {
        UpdateVacancyRequestDto dto = mock(UpdateVacancyRequestDto.class);
        when(vacancyRepository.findById(vacancy.getVacancyId())).thenReturn(Optional.of(vacancy));
        doNothing().when(vacancyMapper).updateVacancyDtoToVacancy(dto, vacancy);
        when(vacancyRepository.save(vacancy)).thenReturn(vacancy);
        when(dto.updateVacancyToContactRequestDto()).thenReturn(updateVacancyToContactRequestDto);
        when(contactRepository.findById(contact.getContactId())).thenReturn(Optional.of(contact));

        UpdateVacancyResponseDto response = vacancyService.updateVacancy(vacancy.getVacancyId(),
            dto);

        assertEquals(vacancy.getVacancyId(), response.vacancyId());
        verify(contactRepository).save(contact);
        verify(outboxEventRepository).save(any());
    }

    @Test
    void updateVacancy_withUpdateContactNotFound_shouldReturnNotFound() {
        UpdateVacancyRequestDto dto = mock(UpdateVacancyRequestDto.class);
        when(vacancyRepository.findById(vacancy.getVacancyId())).thenReturn(Optional.of(vacancy));
        doNothing().when(vacancyMapper).updateVacancyDtoToVacancy(dto, vacancy);
        when(vacancyRepository.save(vacancy)).thenReturn(vacancy);
        when(dto.updateVacancyToContactRequestDto()).thenReturn(updateVacancyToContactRequestDto);

        ContactNotFoundException exception = assertThrows(ContactNotFoundException.class,
            () -> vacancyService.updateVacancy(vacancy.getVacancyId(), dto));

        assertEquals(
            ExceptionMessage.CONTACT_NOT_FOUND + ": " + vacancy.getContact().getContactId(),
            exception.getMessage());
        verify(contactRepository, never()).save(any());
        verify(outboxEventRepository, never()).save(any());
    }

    @Test
    void getFilteredVacancyList_ShouldReturnList_WhenVacancyFound() {
        VacancyListGetResponseDto.VacancyListElementDto response =
            mock(VacancyListGetResponseDto.VacancyListElementDto.class);
        when(vacancyRepository.findByFilters(null, null, PageRequest.of(0, 10)))
            .thenReturn(new PageImpl<>(Collections.singletonList(vacancy)));
        when(vacancyMapper.toVacancyListElementDto(vacancy)).thenReturn(response);

        VacancyListGetResponseDto result = vacancyService.getFilteredVacancyList(null, null,
            PageRequest.of(0, 10));

        assertNotNull(result);
        assertEquals(1, result.vacancyList().size());
        assertEquals(response, result.vacancyList().get(0));
    }

    @Test
    void getFilteredVacancyList_ShouldThrowNotFoundException_WhenVacancyNotFound() {
        when(vacancyRepository.findByFilters(VacancyStatus.CLOSED,
            false, PageRequest.of(0, 10)))
            .thenReturn(new PageImpl<>(Collections.emptyList()));

        VacancyNotFoundException exception = assertThrows(VacancyNotFoundException.class,
            () -> vacancyService.getFilteredVacancyList(VacancyStatus.CLOSED, false,
                PageRequest.of(0, 10)));

        assertEquals(
            ExceptionMessage.VACANCIES_NOT_FOUND + ": " + VacancyStatus.CLOSED.getDescription(),
            exception.getMessage());
    }

    @Test
    void getInvalidVacancyId_whenGetDetailedVacancyById_thenVacancyNotFound() {
        UUID id = UUID.randomUUID();
        when(vacancyRepository.findById(Mockito.any(UUID.class))).thenReturn(
            Optional.empty());

        VacancyNotFoundException exception = assertThrows(VacancyNotFoundException.class,
            () -> vacancyService.getDetailedVacancy(id));

        assertEquals(ExceptionMessage.VACANCY_NOT_FOUND + ": " + id, exception.getMessage());
    }

    @Test
    void getValidDto_whenGetDetailedVacancyById_thenFoundVacancy() {
        when(vacancyRepository.findById(Mockito.any(UUID.class))).thenReturn(
            Optional.of(vacancy));
        when(vacancyMapper.toDetailedVacancyResponseDto(Mockito.any(Vacancy.class)))
            .thenReturn(detailedVacancyResponseDto);

        DetailedVacancyResponseDto result = vacancyService.getDetailedVacancy(UUID.randomUUID());

        assertEquals(detailedVacancyResponseDto.vacancyId(), result.vacancyId());
        assertEquals(detailedVacancyResponseDto.title(), result.title());
        assertEquals(detailedVacancyResponseDto.descriptionShort(), result.descriptionShort());
        assertEquals(detailedVacancyResponseDto.experience(), result.experience());
        assertEquals(detailedVacancyResponseDto.skills(), result.skills());
        assertEquals(detailedVacancyResponseDto.scheduleWork(), result.scheduleWork());
        assertEquals(detailedVacancyResponseDto.employType(), result.employType());
        assertEquals(detailedVacancyResponseDto.salary(), result.salary());
    }

    @Test
    @DisplayName("Выбрасывает VacancyNotFoundException если вакансии не найден")
    void ThrowVacancyNotFoundException_WhenVacancyNotFound() {

        when(vacancyRepository.findById(notValidId)).thenReturn(Optional.empty());

        VacancyNotFoundException exception = assertThrows(VacancyNotFoundException.class,
            () -> vacancyService.updateVacancyStatus(notValidId, updateVacancyStatusRequestDto));

        assertEquals(ExceptionMessage.VACANCY_NOT_FOUND + ": " + notValidId,
            exception.getMessage());
    }

    @Test
    @DisplayName("Обновляет статус вакансии и сохраняет изменения")
    void shouldUpdateVacancyStatus_WhenVacancyFound() {

        when(vacancyRepository.findById(validId)).thenReturn(Optional.of(vacancy));
        vacancyService.updateVacancyStatus(validId, updateVacancyStatusRequestDto);

        ArgumentCaptor<Vacancy> vacancyCaptor = ArgumentCaptor.forClass(Vacancy.class);

        verify(vacancyMapper, times(1)).updateVacancyStatusDtoToVacancy(
            updateVacancyStatusRequestDto, vacancy);

        verify(vacancyRepository).save(vacancyCaptor.capture());
        assertSame(vacancy, vacancyCaptor.getValue());
    }
}
