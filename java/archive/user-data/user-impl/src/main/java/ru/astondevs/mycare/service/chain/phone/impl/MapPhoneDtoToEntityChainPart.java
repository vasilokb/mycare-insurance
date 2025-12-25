package ru.astondevs.mycare.service.chain.phone.impl;

import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.phone.PhoneToCreateDto;
import ru.astondevs.mycare.mapper.phone.PhoneMapper;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.Phone;
import ru.astondevs.mycare.service.chain.dto.PhoneProcessDto;
import ru.astondevs.mycare.service.chain.phone.PhoneChainPart;

/**
 * Вторая {@linkplain PhoneChainPart цепочки} процессов
 *
 * @author Filipp Stavcev
 */
@Component
@Slf4j
@Setter
@Order(2)
@RequiredArgsConstructor
public class MapPhoneDtoToEntityChainPart implements PhoneChainPart {

    private final PhoneMapper mapper;

    /**
     * Преобразует {@link PhoneToCreateDto} в {@link Phone} и устанавливает связь с {@link Individual}
     *
     * @param previousData Предыдущие данные для обработки
     * @return PhoneProcessDto с информацией о преобразованном телефоне
     */
    @Override
    public PhoneProcessDto process(PhoneProcessDto previousData) {
        Phone phone = getPhone(previousData);

        previousData.setPhone(phone);

        return previousData;
    }

    /**
     * Преобразует данные из DTO в {@link Phone} и устанавливает {@link Individual}
     *
     * @param previousData объект PhoneProcessDto, содержащий данные для создания телефона и информацию о физ.лице
     * @return объект Phone с установленными данными из DTO и объектом Individual
     */
    private Phone getPhone(PhoneProcessDto previousData) {
        Phone phone = mapper.mapToEntity(previousData.getPhoneToCreateDto());
        phone.setIndividual(previousData.getIndividual());

        return phone;
    }
}
