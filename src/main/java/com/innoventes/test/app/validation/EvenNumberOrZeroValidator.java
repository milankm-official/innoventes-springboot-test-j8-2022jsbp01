package com.innoventes.test.app.validation;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class EvenNumberOrZeroValidator implements ConstraintValidator<EvenNumberOrZero, Number> {

	@Override
	public boolean isValid(Number value, ConstraintValidatorContext context) {
		if (value == null) {
			return true;
		}

		if (!(value instanceof Integer) && !(value instanceof Long)) {
			return false;
		}

		return value.longValue() % 2 == 0;
	}
}
