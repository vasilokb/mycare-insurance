package ru.astondevs.mycare.kafkastarter.util;

import java.util.concurrent.ThreadLocalRandom;
import org.springframework.lang.NonNull;
import org.springframework.util.backoff.BackOffExecution;
import org.springframework.util.backoff.ExponentialBackOff;
import java.util.Random;

/**
 * Расширение стандартного {@link ExponentialBackOff}, добавляющее механизм "джиттера" (jitter).
 * <p>
 * Джиттер вносит контролируемый случайный разброс в интервалы между повторными попытками.
 * Это критически важный механизм для высоконагруженных распределенных систем, так как он
 * предотвращает проблему "громоподобного стада" (Thundering Herd), когда множество
 * экземпляров сервиса одновременно пытаются повторить операцию после массового сбоя,
 * создавая синхронизированные волны нагрузки на восстанавливающуюся систему.
 * <p>
 * Этот класс реализован по паттерну "Декоратор" поверх стандартной логики {@link ExponentialBackOff}.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public class JitteryExponentialBackOff extends ExponentialBackOff {

    /**
     * Коэффициент, определяющий максимальное отклонение от базового интервала.
     * Например, значение 0.1 означает случайное отклонение в диапазоне +/- 10%.
     */
    private final double jitterFactor;

    /**
     * Конструктор для создания экземпляра.
     *
     * @param initialInterval Начальный интервал в миллисекундах.
     * @param multiplier      Множитель для экспоненциального роста интервала.
     * @param jitterFactor    Коэффициент джиттера (от 0.0 до 1.0).
     */
    public JitteryExponentialBackOff(
        long initialInterval,
        double multiplier,
        double jitterFactor
    ) {
        super(initialInterval, multiplier);

        if (jitterFactor < 0 || jitterFactor > 1) {
            throw new IllegalArgumentException("Jitter factor must be between 0 and 1");
        }
        this.jitterFactor = jitterFactor;
    }

    /**
     * Переопределенный фабричный метод. Вместо стандартного {@link BackOffExecution}
     * создает и возвращает наш декорированный экземпляр {@link JitteryBackOffExecution},
     * который и реализует логику джиттера.
     *
     * @return Новый экземпляр таймера с джиттером.
     */
    @Override
    @NonNull
    public BackOffExecution start() {

        return new JitteryBackOffExecution(super.start());
    }

    /**
     * Внутренний класс-декоратор, реализующий логику джиттера.
     * Он инкапсулирует и "украшает" поведение стандартного {@link BackOffExecution}.
     */
    private class JitteryBackOffExecution implements BackOffExecution {

        /**
         * "Оборачиваемый" экземпляр стандартного {@link BackOffExecution}.
         */
        private final BackOffExecution delegate;

        private JitteryBackOffExecution(BackOffExecution delegate) {
            this.delegate = delegate;
        }

        /**
         * Вычисляет следующий интервал задержки с добавлением случайного отклонения.
         *
         * @return Следующий интервал в миллисекундах или {@link #STOP}, если попытки исчерпаны.
         */
        @Override
        public long nextBackOff() {
            long nextInterval = delegate.nextBackOff();
            if (nextInterval == STOP) {
                return STOP;
            }

            double randomValue = ThreadLocalRandom.current().nextDouble();

            long jitterDelta =
                (long) (nextInterval * jitterFactor * (randomValue * 2 - 1));

            return Math.max(0, nextInterval + jitterDelta);
        }
    }
}
