package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import ru.astondevs.mycare.event.client.ClientCreateEvent;
import ru.astondevs.mycare.model.entity.Client;

/**
 * Маппер для преобразования между DTO и Entity {@link Client}.
 * <p>
 * Использует MapStruct для генерации реализации, обеспечивая безопасность типов и высокую
 * производительность. Интерфейс игнорирует не сопоставленные поля в целевом объекте.
 * </p>
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ClientMapper {

    /**
     * Преобразует событие создания клиента в сущность клиента.
     * <p>
     * Метод используется при получении {@link ClientCreateEvent} для формирования нового объекта
     * {@link Client}, готового к сохранению в базу данных. Явно маппится поле {@code clientType}.
     * </p>
     *
     * @param clientCreateEvent Событие (DTO), содержащее данные для создания нового клиента. Не
     *                          должно быть null.
     * @return Сущность {@link Client}, заполненная данными из события. Не null.
     */
    @Mapping(target = "clientType", source = "clientCreateEvent.clientType")
    Client changeEntity(ClientCreateEvent clientCreateEvent);
}
