package ru.astondevs.mycare.service.chain.company.impl;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.personforcontact.PersonForContactChainMapper;
import ru.astondevs.mycare.model.entity.PersonForContact;
import ru.astondevs.mycare.repository.PersonForContactRepository;
import ru.astondevs.mycare.service.chain.company.CompanyChainPart;
import ru.astondevs.mycare.service.chain.dto.CompanyProcessDto;

/**
 * Вторая часть {@linkplain CompanyChainPart цепочки} процессов
 *
 * @author Egor Chagorov
 */
@Component
@Slf4j
@Order(2)
@RequiredArgsConstructor
public class MapAndSavePersonForContactChainPart implements CompanyChainPart {

    private final PersonForContactChainMapper mapper;
    private final PersonForContactRepository repository;

    /**
     * Метод для обработки данных компании и сохранения {@link PersonForContact}
     *
     * @param previous DTO, содержащий данные компании для обработки
     * @return {@link CompanyProcessDto} с обновленными данными {@link PersonForContact}
     */
    @Override
    public CompanyProcessDto process(CompanyProcessDto previous) {
        @Valid @NotNull(message = "Поле personForContact не может быть пустым.")
        PersonForContact contactDto = previous.getCompanyDto().getPersonForContact();

        PersonForContact personForContact = mapper.mapToChainEntity(contactDto);
        personForContact = mapper.setAdditionalFields(personForContact, previous.getCompany());
        personForContact = repository.save(personForContact);

        previous.setPersonForContact(personForContact);

        return previous;
    }
}
