package ru.astondevs.mycare.kafkastarter.properties.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;
import java.util.Set;

/**
 * Валидатор, реализующий условную логику для {@link ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties}.
 * <p>
 * Этот класс является "оркестратором" валидации. Он проверяет флаги {@code enabled}
 * в каждом конфигурационном блоке ({@code strictProducerProperties}, {@code consumerProperties} и т.д.)
 * и запускает соответствующую группу валидации (@link ProducerValidationGroup},
 * {@link ConsumerValidationGroup}), только если блок активен.
 * <p>
 * Такой подход обеспечивает отсутствие валидации
 * на отключенных компонентах, избавляя от необходимости прописывать фиктивные значения.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Component
@RequiredArgsConstructor
public class ConditionalValidator
    implements ConstraintValidator<ConditionalValidation, KafkaStarterProperties> {

    /**
     * Стандартный инстанс валидатора из Spring Context, который используется для
     * делегирования фактического выполнения проверок.
     */
    private final Validator validator;

    /**
     * Основной метод, реализующий логику условной валидации.
     *
     * @param properties Объект со всеми свойствами стартера.
     * @param context    Контекст валидации для регистрации нарушений.
     * @return {@code true}, если все проверки для всех активных компонентов прошли успешно.
     */
    @Override
    public boolean isValid(
        KafkaStarterProperties properties,
        ConstraintValidatorContext context
    ) {
        boolean isOverallValid = true;

        if (properties.getStrictProducerProperties() != null
            && properties.getStrictProducerProperties().isEnabled()) {

            isOverallValid &= validateComponent(
                properties.getStrictProducerProperties(),
                "strictProducerProperties",
                context,
                ProducerValidationGroup.class
            );
        }

        if (properties.getNonStrictProducerProperties() != null
            && properties.getNonStrictProducerProperties().isEnabled()) {

            isOverallValid &= validateComponent(
                properties.getNonStrictProducerProperties(),
                "nonStrictProducerProperties",
                context,
                ProducerValidationGroup.class
            );
        }

        if (properties.getConsumer() != null
            && properties.getConsumer().isEnabled()) {

            isOverallValid &= validateComponent(
                properties.getConsumer(),
                "consumer",
                context,
                ConsumerValidationGroup.class
            );
        }

        if (properties.getMdc() != null
            && properties.getMdc().isEnabled()) {

            isOverallValid &= validateComponent(
                properties.getMdc(),
                "mdc",
                context,
                MdcValidationGroup.class
            );
        }

        return isOverallValid;
    }

    /**
     * Вспомогательный метод для запуска валидации для конкретного объекта и группы.
     * <p>
     * Он делегирует проверку стандартному валидатору и, в случае обнаружения нарушений,
     * преобразует их, добавляя правильный префикс пути (например, "consumerProperties."),
     * чтобы сообщение об ошибке было максимально точным.
     *
     * @param componentProperties     Объект свойств для валидации (например, {@code ConsumerProperties}).
     * @param parentNode Имя поля в родительском классе (например, "consumerProperties").
     * @param context    Общий контекст валидации.
     * @param group      Класс группы валидации, которую нужно активировать.
     * @param <T>        Тип валидируемого объекта.
     * @return {@code true}, если нарушений не найдено, иначе {@code false}.
     */
    private <T> boolean validateComponent(
        T componentProperties,
        String parentNode,
        ConstraintValidatorContext context,
        Class<?> group
    ) {
        Set<ConstraintViolation<T>> violations = validator.validate(componentProperties, group);

        if (!violations.isEmpty()) {
            context.disableDefaultConstraintViolation();

            for (ConstraintViolation<T> violation : violations) {
                String propertyPath = parentNode + "." + violation.getPropertyPath().toString();

                context.buildConstraintViolationWithTemplate(violation.getMessage())
                    .addPropertyNode(propertyPath)
                    .addConstraintViolation();
            }
            return false;
        }

        return true;
    }
}
