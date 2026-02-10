package com.tradingpsy.backend.service.validator;

import org.springframework.stereotype.Component;

/**
 * Component for validating user data.
 */
@Component
public class UserValidator {

    /**
     * Validates user registration data.
     *
     * @param email    the email to validate
     * @param password the password to validate
     * @throws IllegalArgumentException if validation fails
     */
    public void validate(String email, String password) {
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format");
        }
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters long");
        }
        if (!password.matches(".*[A-Z].*")) {
            throw new IllegalArgumentException("Password must contain at least one uppercase letter");
        }
        if (!password.matches(".*[^a-zA-Z0-9].*")) {
            throw new IllegalArgumentException("Password must contain at least one special character");
        }
    }

    /**
     * Checks if the email format is valid.
     *
     * @param email the email string
     * @return true if valid, false otherwise
     */
    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$");
    }
}
