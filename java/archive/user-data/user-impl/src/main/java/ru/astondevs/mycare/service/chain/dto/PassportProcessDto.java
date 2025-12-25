package ru.astondevs.mycare.service.chain.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.individual.archive.IndividualArchiveDto;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.IndividualArchive;

/**
 * Объект передачи данных для информации о процессе обработки паспорта
 *
 * @author Egor Chagorov
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PassportProcessDto {

    /**
     * id физ.лица
     */
    private UUID individualId;

    /**
     * DTO архива физ.лица
     */
    private IndividualArchiveDto individualArchiveDto;

    /**
     * Объект физ.лица
     */
    private Individual individual;

    /**
     * Объект архива физ.лица
     */
    private IndividualArchive individualArchive;
}
