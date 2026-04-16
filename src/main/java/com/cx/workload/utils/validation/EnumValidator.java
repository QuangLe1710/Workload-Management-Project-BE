package com.cx.workload.utils.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class EnumValidator implements ConstraintValidator<ValidEnum, String> {

    private final MessageSource messageSource;

    private Set<String> acceptedValues;
    private String enumValues;
    private String messageKey;

    public EnumValidator(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @Override
    public void initialize(ValidEnum annotation) {
        acceptedValues = Arrays.stream(annotation.enumClass().getEnumConstants())
                .map(Enum::name)
                .collect(Collectors.toSet());
        enumValues = String.join(", ", acceptedValues);
        String rawMessage = annotation.message();
        if (rawMessage.startsWith("{") && rawMessage.endsWith("}")) {
            messageKey = rawMessage.substring(1, rawMessage.length() - 1);
        } else {
            messageKey = null;
        }
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        boolean isValid = acceptedValues.contains(value);

        if (!isValid) {
            context.disableDefaultConstraintViolation();
            String message;
            if (messageKey != null) {
                message = messageSource.getMessage(messageKey, new Object[]{enumValues}, LocaleContextHolder.getLocale());
            } else {
                message = "Invalid value. Valid values are: " + enumValues;
            }
            context.buildConstraintViolationWithTemplate(message).addConstraintViolation();
        }

        return isValid;
    }
}
