package com.innoventes.test.app.validation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class EvenNumberOrZeroTest {

	private static ValidatorFactory validatorFactory;
	private static Validator validator;

	@BeforeAll
	static void setUp() {
		validatorFactory = Validation.buildDefaultValidatorFactory();
		validator = validatorFactory.getValidator();
	}

	@AfterAll
	static void tearDown() {
		validatorFactory.close();
	}

	@Test
	void acceptsEvenIntegerValuesIncludingZero() {
		assertValid(new IntegerValue(0));
		assertValid(new IntegerValue(4));
		assertValid(new IntegerValue(-2));
	}

	@Test
	void rejectsOddIntegerValues() {
		assertInvalid(new IntegerValue(3));
	}

	@Test
	void acceptsEvenLongValuesIncludingZero() {
		assertValid(new LongValue(0L));
		assertValid(new LongValue(4L));
		assertValid(new LongValue(-2L));
	}

	@Test
	void rejectsOddLongValues() {
		assertInvalid(new LongValue(3L));
	}

	@Test
	void acceptsNullValues() {
		assertValid(new IntegerValue(null));
		assertValid(new LongValue(null));
	}

	private void assertValid(Object value) {
		assertTrue(validator.validate(value).isEmpty());
	}

	private void assertInvalid(Object value) {
		Set<?> violations = validator.validate(value);
		assertFalse(violations.isEmpty());
	}

	private static class IntegerValue {
		@EvenNumberOrZero
		private final Integer value;

		private IntegerValue(Integer value) {
			this.value = value;
		}
	}

	private static class LongValue {
		@EvenNumberOrZero
		private final Long value;

		private LongValue(Long value) {
			this.value = value;
		}
	}
}
