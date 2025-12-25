package ru.astondevs.mycare.service.chain.phone.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.repository.PhoneRepository;
import ru.astondevs.mycare.service.chain.dto.PhoneProcessDto;
import ru.astondevs.mycare.service.chain.phone.PhoneChainPart;

/**
 * Третья {@linkplain PhoneChainPart цепочки} процессов
 *
 * @author Filipp Stavcev
 */
@Component
@Slf4j
@Order(3)
@RequiredArgsConstructor
public class SavePhoneEntityChainPart implements PhoneChainPart {

    private final PhoneRepository repository;

    /**
     * Обрабатывает данные, сохраняя сущность Phone в репозиторий
     *
     * @param previousData Предыдущие данные для обработки
     * @return PhoneProcessDto с сохраненной информацией о телефоне
     */
    @Override
    public PhoneProcessDto process(PhoneProcessDto previousData) {
        repository.save(previousData.getPhone());

        return previousData;
    }
}
