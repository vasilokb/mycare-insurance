package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.ExceptionMessage.EXCEPTION_MESSAGE_PATTERN;

import jakarta.transaction.Transactional;
import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.request.CreateVacancyDtoRequest;
import ru.astondevs.mycare.dto.request.DeleteVacanciesDtoRequest;
import ru.astondevs.mycare.dto.request.UpdateVacancyRequestDto;
import ru.astondevs.mycare.dto.request.UpdateVacancyStatusRequestDto;
import ru.astondevs.mycare.dto.request.VacancyDeleteDto;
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
import ru.astondevs.mycare.model.entity.OutboxEvent;
import ru.astondevs.mycare.model.entity.Vacancy;
import ru.astondevs.mycare.model.enums.EventType;
import ru.astondevs.mycare.model.enums.VacancyStatus;
import ru.astondevs.mycare.repository.InfoContactRepository;
import ru.astondevs.mycare.repository.InfoOfficeRepository;
import ru.astondevs.mycare.repository.InfoVacancyRepository;
import ru.astondevs.mycare.repository.OutboxEventRepository;
import ru.astondevs.mycare.service.InfoVacancyService;
import ru.astondevs.mycare.service.MapperService;
import ru.astondevs.mycare.util.ExceptionMessage;

/**
 * Реализация сервиса для {@linkplain Vacancy вакансий}
 *
 * @author Zolin Egor
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class InfoVacancyServiceImpl implements InfoVacancyService {

    private final InfoVacancyRepository vacancyRepository;
    private final InfoContactRepository contactRepository;
    private final InfoOfficeRepository officeRepository;
    private final VacancyMapper vacancyMapper;
    private final ContactMapper contactMapper;
    private final OutboxEventRepository outboxEventRepository;
    private final MapperService mapperService;

    /**
     * Получение активных вакансий
     *
     * @return список вакансий
     */
    @Override
    public List<VacancyGetResponseDto> getVacancies() {
        List<Vacancy> vacancyList = vacancyRepository.findByIsActiveTrue();
        if (vacancyList.isEmpty()) {
            throw new VacancyNotFoundException(ExceptionMessage.VACANCIES_NOT_FOUND);
        }
        return vacancyList
            .stream()
            .map(vacancyMapper::toVacancyGetResponseDto)
            .toList();
    }

    @Override
    @Transactional
    public CreateVacancyDtoResponse createVacancy(CreateVacancyDtoRequest createVacancyDtoRequest) {
        Contact contact = contactMapper.toContactFromCreateContactDto(
            createVacancyDtoRequest.contactDto());
        Contact savedContact = contactRepository.save(contact);

        Office foundOffice = officeRepository.findById(createVacancyDtoRequest.officeId())
            .orElseThrow(() -> new OfficeNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ExceptionMessage.OFFICE_NOT_FOUND_BY_ID,
                    createVacancyDtoRequest.officeId().toString())));

        Vacancy vacancy = vacancyMapper.toVacancyFromCreateVacancyDto(createVacancyDtoRequest);
        vacancy.setContact(savedContact);
        vacancy.setOffice(foundOffice);
        vacancy.setIsActive(true);
        vacancyRepository.save(vacancy);

        return vacancyMapper.toCreateVacancyDtoFromVacancy(vacancy);
    }

    @Override
    @Transactional
    public UpdateVacancyResponseDto updateVacancy(UUID vacancyId, UpdateVacancyRequestDto dto) {
        Vacancy existingVacancy = vacancyRepository.findById(vacancyId)
            .orElseThrow(() -> new VacancyNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.VACANCY_NOT_FOUND,
                    vacancyId)));

        vacancyMapper.updateVacancyDtoToVacancy(dto, existingVacancy);
        Vacancy updatedVacancy = vacancyRepository.save(existingVacancy);

        Optional.ofNullable(dto.updateVacancyToOfficeRequestDto())
            .ifPresent(officeDto -> {
                UUID officeId = existingVacancy.getOffice().getOfficeId();
                Office existingOffice = officeRepository.findById(officeId)
                    .orElseThrow(() -> new OfficeNotFoundException(
                        MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                            ExceptionMessage.OFFICE_NOT_FOUND_BY_ID,
                            officeId.toString())));

                if (officeDto.officeName() != null) {
                    existingOffice.setOfficeName(officeDto.officeName());
                }
                officeRepository.save(existingOffice);
            });

        Optional.ofNullable(dto.updateVacancyToContactRequestDto())
            .ifPresent(contactDto -> {
                UUID contactId = existingVacancy.getContact().getContactId();
                Contact existingContact = contactRepository.findById(contactId)
                    .orElseThrow(() -> new ContactNotFoundException(
                        MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                            ExceptionMessage.CONTACT_NOT_FOUND, contactId.toString())));

                if (contactDto.lastName() != null) {
                    existingContact.setLastName(contactDto.lastName());
                }

                contactRepository.save(existingContact);
            });
        UpdateVacancyResponseDto responseDto = new UpdateVacancyResponseDto(
            vacancyRepository.save(updatedVacancy).getVacancyId());
        String payload = mapperService.mapPayload(responseDto, UpdateVacancyResponseDto.class);

        OutboxEvent event = OutboxEvent.builder()
            .aggregateId(vacancyId)
            .aggregateType("VACANCY")
            .eventType(EventType.VACANCY_UPDATED_EVENT.getValue())
            .eventPayload(payload)
            .createdAt(LocalDateTime.now())
            .processed(false)
            .build();

        outboxEventRepository.save(event);
        return responseDto;
    }


    @Override
    @Transactional
    public DeleteVacanciesDtoResponse deleteVacancies(DeleteVacanciesDtoRequest dtoRequest) {

        List<UUID> requestedIds = dtoRequest.vacancyIds();

        List<UUID> foundIds = vacancyRepository.findAllById(requestedIds).stream()
            .map(Vacancy::getVacancyId)
            .toList();

        if (foundIds.size() != requestedIds.size()) {
            throw new ApplicationException(ExceptionMessage.VACANCIES_UNDELETED);
        }

        vacancyRepository.deleteAllByIdInBatch(requestedIds);

        return new DeleteVacanciesDtoResponse(foundIds);
    }


    @Override
    public VacancyDeleteDto deleteVacancy(UUID vacancyId) {
        if (!vacancyRepository.existsById(vacancyId)) {
            throw new VacancyNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ExceptionMessage.VACANCY_NOT_FOUND, vacancyId.toString()));
        }
        vacancyRepository.deleteById(vacancyId);
        return null;
    }

    /**
     * Получение отфильтрованного списка вакансий
     *
     * @return список вакансий
     */
    @Override
    public VacancyListGetResponseDto getFilteredVacancyList(
        VacancyStatus status,
        Boolean isUpdated,
        Pageable pageable) {
        Page<Vacancy> vacancyPage = vacancyRepository.findByFilters(status, isUpdated, pageable);
        if (vacancyPage.isEmpty()) {
            throw new VacancyNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ExceptionMessage.VACANCIES_NOT_FOUND, status.getDescription()));
        }
        return new VacancyListGetResponseDto(
            vacancyPage.map(vacancyMapper::toVacancyListElementDto).getContent(),
            vacancyPage.getNumberOfElements());
    }

    /**
     * Метод для обновления статуса вакансии
     */
    @Override
    @Transactional
    public void updateVacancyStatus(UUID vacancyId, UpdateVacancyStatusRequestDto dto) {
        Vacancy vacancy = vacancyRepository.findById(vacancyId)
            .orElseThrow(() -> new VacancyNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ExceptionMessage.VACANCY_NOT_FOUND, vacancyId.toString())));

        vacancyMapper.updateVacancyStatusDtoToVacancy(dto, vacancy);

        vacancyRepository.save(vacancy);
    }

    /**
     * Получение подробной информации о вакансии
     *
     * @return Подробная информация о вакансии
     */
    @Override
    public DetailedVacancyResponseDto getDetailedVacancy(UUID vacancyId) {
        Vacancy vacancy = vacancyRepository.findById(vacancyId)
            .orElseThrow(() -> new VacancyNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ExceptionMessage.VACANCY_NOT_FOUND, vacancyId.toString())));
        return vacancyMapper.toDetailedVacancyResponseDto(vacancy);
    }
}
