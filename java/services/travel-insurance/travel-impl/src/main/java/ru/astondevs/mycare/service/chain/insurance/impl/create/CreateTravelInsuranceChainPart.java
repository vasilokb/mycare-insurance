package ru.astondevs.mycare.service.chain.insurance.impl.create;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.TravelInsuranceDto;
import ru.astondevs.mycare.mapper.TravelInsuranceMapper;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.repository.TravelInsuranceRepository;
import ru.astondevs.mycare.service.chain.dto.InsuranceCreateProcessDto;
import ru.astondevs.mycare.service.chain.insurance.InsuranceCreateChainPart;

/**
 * Третья часть {@linkplain InsuranceCreateChainPart цепочки} процессов
 *
         * @author Nazar Darvesh
 */
@Component
@Slf4j
@Order(3)
@RequiredArgsConstructor
public class CreateTravelInsuranceChainPart implements InsuranceCreateChainPart {

    private final TravelInsuranceRepository repository;
    private final TravelInsuranceMapper mapper;

    /**
     * Метод для обработки данных {@link TravelInsurance} и сохранения их в базе данных
     *
     * @param previousData DTO, содержащий данные заявления на страхование
     * @return {@link InsuranceCreateProcessDto} с обновленными данными заявления на страхование
     */
    @Override
    public InsuranceCreateProcessDto process(InsuranceCreateProcessDto previousData) {
        TravelInsuranceDto dto = mapper.toTravelInsuranceDto(
                previousData.getTravelInsuranceRequest());
        dto.setTravelProgram(previousData.getTravelProgramDto());
        dto = mapper.toTravelInsuranceDto(repository.save(mapper.toTravelInsurance(dto)));

        previousData.setTravelInsuranceDto(dto);
        return previousData;
    }
}

