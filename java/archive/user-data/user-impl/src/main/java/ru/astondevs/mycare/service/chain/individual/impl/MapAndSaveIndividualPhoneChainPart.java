package ru.astondevs.mycare.service.chain.individual.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.phone.PhoneToCreateDto;
import ru.astondevs.mycare.mapper.phone.PhoneIndividualChainMapper;
import ru.astondevs.mycare.model.entity.Phone;
import ru.astondevs.mycare.repository.PhoneRepository;
import ru.astondevs.mycare.service.chain.dto.IndividualProcessDto;
import ru.astondevs.mycare.service.chain.individual.IndividualChainPart;

/**
 * Третья часть {@linkplain IndividualChainPart цепочки} процессов
 *
 * @author Dmitrii Baltashov
 */
@Component
@Slf4j
@Order(3)
@RequiredArgsConstructor
public class MapAndSaveIndividualPhoneChainPart implements IndividualChainPart {

    private final PhoneIndividualChainMapper mapper;
    private final PhoneRepository repository;

    /**
     * Метод для обработки данных физ.лица и сохранения телефона
     *
     * @param previous DTO, содержащий данные физ.лица для обработки
     * @return processDataDto с обновленными данными телефона после сохранения
     */
    @Override
    public IndividualProcessDto process(IndividualProcessDto previous) {
        PhoneToCreateDto phoneToCreateDto = previous.getIndividualAddressPhoneDto().getPhone();

        Phone phone = getPhone(previous, phoneToCreateDto);

        previous.setPhone(phone);

        return previous;
    }

    /**
     * Преобразует данные из DTO в {@link Phone}, устанавливает дополнительные поля и сохраняет её
     *
     * @param previous объект IndividualProcessDto, содержащий данные об индивидуальном пользователе
     * @param phoneToCreateDto объект PhoneToCreateDto, содержащий данные для создания телефона
     * @return сохранённый объект Phone с установленными дополнительными полями
     */
    private Phone getPhone(IndividualProcessDto previous, PhoneToCreateDto phoneToCreateDto) {
        Phone phone = mapper.mapToIndividualChainEntity(phoneToCreateDto);

        phone = mapper.setAdditionalFields(phone, previous.getIndividual());
        phone = repository.save(phone);

        return phone;
    }
}
