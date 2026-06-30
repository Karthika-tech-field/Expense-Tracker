package util;

import java.util.regex.Pattern;

/**
 * ValidationUtil.java - Reusable validation methods
 * 
 * Used by Servlets to validate form data on the server side.
 * Server-side validation is required even if JavaScript already
 * validates on the client - because users can bypass JavaScript
 * (e.g., by disabling it or calling servlets directly).
 */
public class ValidationUtil {

    // Regex pattern for a valid email address
    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$");

    // Regex pattern for a 10-digit mobile number
    private static final Pattern MOBILE_PATTERN =
        Pattern.compile("^[0-9]{10}$");

    /** Check if a string is null or empty (after trimming spaces) */
    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    /** Validate email format */
    public static boolean isValidEmail(String email) {
        if (isEmpty(email)) return false;
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /** Validate mobile number (must be exactly 10 digits) */
    public static boolean isValidMobile(String mobile) {
        if (isEmpty(mobile)) return false;
        return MOBILE_PATTERN.matcher(mobile).matches();
    }

    /** Validate password strength (minimum 6 characters) */
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }

    /** Validate that two passwords match (for registration/change password) */
    public static boolean passwordsMatch(String password, String confirmPassword) {
        return password != null && password.equals(confirmPassword);
    }

    /** Validate that an amount is a positive number */
    public static boolean isValidAmount(String amountStr) {
        if (isEmpty(amountStr)) return false;
        try {
            double amount = Double.parseDouble(amountStr);
            return amount > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /** Validate username (letters, numbers, underscore only, 3-50 chars) */
    public static boolean isValidUsername(String username) {
        if (isEmpty(username)) return false;
        return username.matches("^[a-zA-Z0-9_]{3,50}$");
    }
}
