package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.ClientAddressType;

/**
 * Сущность для связи клиента с адресом.
 * <p>
 * Представляет тип адреса клиента (например, домашний, рабочий) и связывает клиента с конкретным
 * адресом.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Entity
@Table(name = "clients_addresses", schema = "client_service")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClientAddress {

    /**
     * Уникальный идентификатор связи.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    /**
     * Связанный клиент.
     */
    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    /**
     * Связанный адрес.
     */
    @ManyToOne
    @JoinColumn(name = "address_id", nullable = false)
    private Address address;

    /**
     * Тип адреса для клиента.
     */
    @Column(name = "type", nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private ClientAddressType type;
}