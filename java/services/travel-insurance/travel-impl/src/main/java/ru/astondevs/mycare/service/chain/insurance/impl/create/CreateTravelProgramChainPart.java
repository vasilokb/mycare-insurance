package ru.astondevs.mycare.service.chain.insurance.impl.create;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.TravelProgramDto;
import ru.astondevs.mycare.mapper.TravelProgramMapper;
import ru.astondevs.mycare.model.entity.TravelProgram;
import ru.astondevs.mycare.repository.TravelProgramRepository;
import ru.astondevs.mycare.service.chain.dto.InsuranceCreateProcessDto;
import ru.astondevs.mycare.service.chain.insurance.InsuranceCreateChainPart;

/**
 * Вторая часть {@linkplain InsuranceCreateChainPart цепочки} процессов
 *
 * @author Nazar Darvesh
 */
@Component
@Slf4j
@Order(2)
@RequiredArgsConstructor
public class CreateTravelProgramChainPart implements InsuranceCreateChainPart {

    private final TravelProgramRepository repository;
    private final TravelProgramMapper mapper;

    /**
     * Метод для обработки данных {@link TravelProgram} и сохранения их в базе данных
     *
     * @param previousData DTO, содержащий данные заявления на страхование
     * @return {@link InsuranceCreateProcessDto} с обновленными данными программы страхования
     */
    @Override
    public InsuranceCreateProcessDto process(InsuranceCreateProcessDto previousData) {
        TravelProgramDto dto = mapper.toTravelProgramDto(previousData.getTravelInsuranceRequest());
        dto.setOptionsPack(previousData.getOptionsDto());
        dto = mapper.toTravelProgramDto(repository.save(mapper.toTravelProgram(dto)));

        previousData.setTravelProgramDto(dto);
        return previousData;
    }
}
