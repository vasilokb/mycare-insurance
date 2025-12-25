package ru.astondevs.mycare.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;
import ru.astondevs.mycare.validator.annotation.ValidUUID;

public class UUIDValidator implements ConstraintValidator<ValidUUID, String> {

  private static final Pattern UUID_PATTERN =
      Pattern.compile(
          "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");

  @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {
    return UUID_PATTERN.matcher(value).matches();
  }
}