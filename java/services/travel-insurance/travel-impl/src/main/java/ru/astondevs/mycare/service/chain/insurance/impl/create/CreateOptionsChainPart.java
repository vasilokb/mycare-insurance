package ru.astondevs.mycare.service.chain.insurance.impl.create;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.OptionsDto;
import ru.astondevs.mycare.mapper.OptionsMapper;
import ru.astondevs.mycare.model.entity.Options;
import ru.astondevs.mycare.repository.OptionsRepository;
import ru.astondevs.mycare.service.chain.dto.InsuranceCreateProcessDto;
import ru.astondevs.mycare.service.chain.insurance.InsuranceCreateChainPart;

/**
 * Первая часть {@linkplain InsuranceCreateChainPart цепочки} процессов
 *
 * @author Nazar Darvesh
 */
@Component
@Slf4j
@Order(1)
@RequiredArgsConstructor
public class CreateOptionsChainPart implements InsuranceCreateChainPart {

    private final OptionsRepository repository;
    private final OptionsMapper mapper;

    /**
     * Метод для обработки данных {@link Options} и сохранения их в базе данных
     *
     * @param previousData DTO, содержащий данные заявления на страхование
     * @return {@link InsuranceCreateProcessDto} с обновленными данными пакета дополнительных опций
     */
    @Override
    public InsuranceCreateProcessDto process(InsuranceCreateProcessDto previousData) {
        Options options = mapper.toOptions(previousData.getTravelInsuranceRequest());
        OptionsDto dto = mapper.toOptionsDto(repository.save(options));

        previousData.setOptionsDto(dto);
        return previousData;
    }
}
