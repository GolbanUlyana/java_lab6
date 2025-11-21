package ua.validators;

import java.time.LocalDate;

import ua.exceptions.InvalidDataException;
import ua.model.Teacher;

public class TeacherValidator {
    
    public static void validateTeacher(String firstName, String lastName, 
                                     LocalDate birthDate, int experienceYears) 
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
            if (experienceYears < 0 || experienceYears > 60) {
                throw new IllegalArgumentException("Experience years must be between 0 and 60");
            }
        } catch (IllegalArgumentException e) {
            throw new InvalidDataException("Некоректні дані викладача: " + e.getMessage(), e);
        }
    }
    
    public static void validateTeacher(Teacher teacher) throws InvalidDataException {
        if (teacher == null) {
            throw new InvalidDataException("Teacher cannot be null");
        }
        validateTeacher(teacher.firstName(), teacher.lastName(), 
                       teacher.birthDate(), teacher.experienceYears());
    }
}