package ru.astondevs.mycare.service.chain.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.phone.PhoneToCreateDto;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.Phone;

/**
 * DTO для обработки информации о телефоне.
 * Используется для передачи данных между слоями приложения при обработке информации о телефонах
 *
 * @author Filipp Stavcev
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PhoneProcessDto {

    /**
     * id физ.лица
     */
    private UUID individualID;

    /**
     * DTO телефона, содержащий информацию о типе и номере телефона
     */
    private PhoneToCreateDto phoneToCreateDto;

    /**
     * Физ.лицо, связанное с телефоном
     */
    private Individual individual;

    /**
     * Сущность телефона, содержащая информацию о телефонном номере и его типе
     */
    private Phone phone;

    /**
     * Результат обработки операции с телефоном
     */
    private boolean result;
}
