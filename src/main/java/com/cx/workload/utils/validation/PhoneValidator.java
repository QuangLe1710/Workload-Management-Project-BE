package com.cx.workload.utils.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.apache.commons.lang3.StringUtils;

import java.util.regex.Pattern;

public class PhoneValidator implements ConstraintValidator<PhoneNumber, String> {

    private static final int MAX_LENGTH = 15;
    private static final Pattern PHONE_PATTERN = Pattern.compile("^[0-9()+ .-]+$");

    @Override
    public void initialize(PhoneNumber constraintAnnotation) {
        // No initialization required
    }

    @Override
    public boolean isValid(String phoneNo, ConstraintValidatorContext context) {
        if (StringUtils.isBlank(phoneNo)) {
            return false;
        }

        if (phoneNo.length() > MAX_LENGTH) {
            return false;
        }

        return PHONE_PATTERN.matcher(phoneNo).matches();
    }
}
