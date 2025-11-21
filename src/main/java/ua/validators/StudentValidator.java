package ua.validators;

import java.time.LocalDate;

import ua.exceptions.InvalidDataException;
import ua.model.Student;

public class StudentValidator {
    
    public static void validateStudent(String firstName, String lastName, LocalDate birthDate,
                                     String email, LocalDate enrollmentDate) 
                                     throws InvalidDataException {
        try {
            if (!ua.util.ValidationHelper.isValidName(firstName)) {
                throw new IllegalArgumentException("Invalid first name");
            }
            if (!ua.util.ValidationHelper.isValidName(lastName)) {
                throw new IllegalArgumentException("Invalid last name");
            }
            if (!ua.util.ValidationHelper.isValidDate(birthDate)) {
                throw new IllegalArgumentException("Invalid birth date");
            }
            if (!ua.util.ValidationHelper.isValidEmail(email)) {
                throw new IllegalArgumentException("Invalid email format");
            }
            if (!ua.util.ValidationHelper.isValidDate(enrollmentDate)) {
                throw new IllegalArgumentException("Invalid enrollment date");
            }
        } catch (IllegalArgumentException e) {
            throw new InvalidDataException("Некоректні дані студента: " + e.getMessage(), e);
        }
    }
    
    public static void validateStudent(Student student) throws InvalidDataException {
        if (student == null) {
            throw new InvalidDataException("Student cannot be null");
        }
        validateStudent(student.firstName(), student.lastName(), student.birthDate(),
                       student.email(), student.enrollmentDate());
    }
}