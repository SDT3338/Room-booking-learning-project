package com.booking;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.booking.users.UserValidator;

public class UserValidatorTest {
    @Test
    public void testName() {
        assertDoesNotThrow(() -> UserValidator.validateName("Dmitry"));
    }

    @Test
    public void testInvalidName() {
        assertThrows(IllegalArgumentException.class, () -> UserValidator.validateName(" "));
    }

    @Test
    public void testEmail() {
        assertDoesNotThrow(() -> UserValidator.validateEmail("test@test.ru"));
    }

    @Test
    public void testInvalidEmail() {
        assertThrows(IllegalArgumentException.class, () -> UserValidator.validateEmail("incorect email"));
    }
}
