package util;

import com.fasterxml.uuid.Generators;
import com.fasterxml.uuid.impl.TimeBasedEpochGenerator;

import java.util.UUID;

/**
 * Утилита для генерации UUID v7. Заменяет стандартный UUID.randomUUID().
 */
public class UuidCreator {


    private static final TimeBasedEpochGenerator GENERATOR = Generators.timeBasedEpochGenerator();


    private UuidCreator() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * Генерирует новый UUID версии 7 (сортируемый по времени).
     *
     * @return UUID v7
     */
    public static UUID timeBasedRandomUUID() {
        return GENERATOR.generate();
    }
}
