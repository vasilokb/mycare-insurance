package ru.astondevs.mycare.kafkastarter.properties.common;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.NestedConfigurationProperty;

/**
 * Агрегирующий класс для общих свойств, применимых как к продюсерам, так и к консьюмерам.
 * <p>
 * Создан для логической группировки и будущей расширяемости сквозных настроек
 * (например, SASL). В данный момент содержит только SSL-конфигурацию.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@Setter
public class CommonProperties {

    /**
     * Вложенная конфигурация для всех настроек, связанных с SSL/TLS.
     */
    @NestedConfigurationProperty
    private SslProperties ssl = new SslProperties();
}
