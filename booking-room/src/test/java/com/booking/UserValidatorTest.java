package com.booking;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserValidator {

    public static final Logger logger =
            LoggerFactory.getLogger(UserValidator.class);

    public static void validateName(String name) {
        if (name == null || name.isBlank()) {
            logger.warn("Введено пустое имя пользователя");
            throw new IllegalArgumentException("Неверное введеное имя");
        }
    }

    public static void validateEmail(String email) {
        if (email == null || email.isBlank()) {
            logger.warn("Введен пустой email");
            throw new IllegalArgumentException("Неверно введенный email");
        }

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9_.-]+$";

        if (!email.matches(regex)) {
            logger.warn("Введен некорректный email");
            throw new IllegalArgumentException("Некорректный ввод email");
        }
    }
}