package ru.astondevs.mycare.util;

import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Вспомогательный класс для валидации возраста сотрудника компании и для облегчения тестирования.
 */

@Configuration
public class TimeConfig {

    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }
}
