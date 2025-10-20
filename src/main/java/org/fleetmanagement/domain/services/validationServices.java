package org.fleetmanagement.domain.services;

import org.fleetmanagement.domain.model.ContactDetail;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public class validationServices {
    public static void validateString(String str, String fieldName) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or empty");
        }
    }

    public static void validateEmail(String email) {
        validateString(email, "Email");
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (!email.matches(emailRegex)) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }

    public static void validatePhoneNumber(String phoneNumber) {
        validateString(phoneNumber, "Phone number");
        String phoneRegex = "^\\+\\d{1,3}\\d{4,14}$";
        if (!phoneNumber.matches(phoneRegex)) {
            throw new IllegalArgumentException("Invalid phone number format");
        }
    }

    public static void validateInteger(int num, String fieldName) {
        if (num < 0) {
            throw new IllegalArgumentException(fieldName + " cannot be negative");
        }
    }

    public static void validateDouble(double num, String fieldName) {
        if (num < 0) {
            throw new IllegalArgumentException(fieldName + " cannot be negative");
        }
    }

    public static void validateDate(Date date, String fieldName) {
        if (date == null) {
            throw new IllegalArgumentException(fieldName + " cannot be null");
        }
    }

    public static void validateBoolean(Boolean bool, String fieldName) {
        if (bool == null) {
            throw new IllegalArgumentException(fieldName + " cannot be null");
        }
    }
    public static void validateNotNull(Object obj, String fieldName) {
        if (obj == null) {
            throw new IllegalArgumentException(fieldName + " cannot be null");
        }
    }
    public static void validateNotEmpty(List list, String fieldName) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or empty");
        }
    }
    public static void validateDate(LocalDateTime dateTime, String fieldName) {
        if (dateTime == null) {
            throw new IllegalArgumentException(fieldName + " cannot be null");
        }
    }
    public static void validateContactDetail(ContactDetail contactDetail) {
        validateNotNull(contactDetail, "Contact Detail");
        validateString(contactDetail.getFirstName(), "First Name");
        validateString(contactDetail.getLastName(), "Last Name");
        validatePhoneNumber(contactDetail.getPhoneNumber());
    }
}
