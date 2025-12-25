package ru.astondevs.mycare.service;

import java.util.List;
import java.util.UUID;
import org.springframework.web.multipart.MultipartFile;
import ru.astondevs.mycare.dto.request.AutoClaimCreationRequestDto;
import ru.astondevs.mycare.dto.request.ClaimRejectStatusDto;
import ru.astondevs.mycare.dto.response.AutoClaimCreationResponseDto;
import ru.astondevs.mycare.dto.response.AutoClaimInfoResponseDto;
import ru.astondevs.mycare.kafka.dto.ClaimStatusUpdateDto;
import ru.astondevs.mycare.model.entity.AutoInsuranceClaim;

/**
 * Сервис для работы с {@linkplain AutoInsuranceClaim} заявками на получение страховой выплаты
 *
 * @author Mikhail Snikhovskii
 */
public interface AutoInsuranceClaimService {

    /**
     * Метод для создания заявки на получение страховой выплаты
     *
     * @param requestDto    DTO, содержащее информацию из запроса на создание заявки на получение
     *                      страховой выплаты
     * @param documentFile Файл, содержащий документ
     * @return AutoClaimCreationResponseDto DTO, содержащее идентификатор созданной заявки на
     * получение страховой выплаты
     */
    AutoClaimCreationResponseDto create(AutoClaimCreationRequestDto requestDto,
        List<MultipartFile> documentFile);

    /**
     * Метод для получения подробной информации о заявке на получение страховой выплаты
     *
     * @param claimId идентификатор запрашиваемой заявки
     * @return AutoClaimInfoResponseDto DTO, содержащий подробную информацию о заявке
     */
    AutoClaimInfoResponseDto getClaimInfoById(UUID claimId);

    /**
     * Метод для отклонения статуса заявки на получение страховой выплаты по результатам ее
     * рассмотрения
     *
     * @param claimId    идентификатор заявки на получение страховой выплаты
     * @param requestDto ДТО с информацией о результате рассмотрения заявки
     */
    void rejectClaim(UUID claimId, ClaimRejectStatusDto requestDto);

    /**
     * Метод для одобрения статуса заявки на получение страховой выплаты по результатам ее
     * рассмотрения
     *
     * @param claimId идентификатор заявки на получение страховой выплаты
     */
    void approveClaim(UUID claimId);

    /**
     * Метод для возврата коллекции заявок по идентификатору пользователя
     *
     * @param individualId идентификатор пользователя
     * @return коллекция List<AutoClaimInfoResponseDto>, содержащая список заявок пользователя
     */
    List<AutoClaimInfoResponseDto> getClaimByIndividualId(UUID individualId);

    /**
     * Метод для обработки статуса заявки на получение страховой выплаты по результатам ее
     * рассмотрения.
     */
    void updateClaimStatusWithOutbox(UUID claimId, ClaimStatusUpdateDto statusUpdateDto);
}