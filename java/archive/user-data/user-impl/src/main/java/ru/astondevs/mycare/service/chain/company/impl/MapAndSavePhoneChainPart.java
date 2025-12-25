package ru.astondevs.mycare.service.chain.company.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.phone.PhoneCreateDto;
import ru.astondevs.mycare.mapper.phone.PhoneCompanyChainMapper;
import ru.astondevs.mycare.model.entity.Phone;
import ru.astondevs.mycare.repository.PhoneRepository;
import ru.astondevs.mycare.service.chain.company.CompanyChainPart;
import ru.astondevs.mycare.service.chain.dto.CompanyProcessDto;

/**
 * Пятая часть {@linkplain CompanyChainPart цепочки} процессов
 *
 * @author Egor Chagorov
 */
@Component
@Slf4j
@Order(5)
@RequiredArgsConstructor
public class MapAndSavePhoneChainPart implements CompanyChainPart {

    private final PhoneCompanyChainMapper mapper;
    private final PhoneRepository repository;

    /**
     * Метод для обработки данных компании и сохранения телефона
     *
     * @param previous DTO, содержащий данные компании для обработки
     * @return processDataDto с обновленными данными телефона после сохранения
     */
    @Override
    public CompanyProcessDto process(CompanyProcessDto previous) {
        PhoneCreateDto phoneDto = previous.getCompanyDto().getPhone();

        Phone phone = mapper.mapToCompanyChainEntity(phoneDto);
        phone = mapper.setAdditionalFields(phone, previous.getCompany());
        phone = repository.save(phone);

        previous.setPhone(phone);

        return previous;
    }
}
