package com.dandaev.edu.service.impl;

import com.dandaev.edu.models.Student;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

@Service
public class StudentValidationService {

    public void validateStudent(Student student) {
        if (student.getFirstName() == null || student.getFirstName().trim().isEmpty()) {
            throw new IllegalArgumentException("First name is required");
        }

        if (student.getLastName() == null || student.getLastName().trim().isEmpty()) {
            throw new IllegalArgumentException("Last name is required");
        }

        if (student.getEmail() == null || !isValidEmail(student.getEmail())) {
            throw new IllegalArgumentException("Valid email is required");
        }

        if (student.getDateOfBirth() != null && student.getDateOfBirth().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date of birth cannot be in the future");
        }
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
}
