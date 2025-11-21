package ua.validators;

import java.time.LocalDate;

import ua.exceptions.InvalidDataException;
import ua.model.Course;
import ua.model.CourseLevel;

public class CourseValidator {
    
    public static void validateCourse(String name, String description, int credits,
                                    LocalDate startDate, CourseLevel level) 
                                    throws InvalidDataException {
        try {
            if (!ua.util.ValidationHelper.isNotEmpty(name)) {
                throw new IllegalArgumentException("Course name cannot be empty");
            }
            if (description == null) {
                throw new IllegalArgumentException("Description cannot be null");
            }
            if (!ua.util.ValidationHelper.isValidCredits(credits)) {
                throw new IllegalArgumentException("Credits must be between 1 and 10");
            }
            // ВИПРАВЛЕНА ВАЛІДАЦІЯ ДАТИ - дозволяємо майбутні дати
            if (startDate == null || startDate.isBefore(LocalDate.now())) {
                throw new IllegalArgumentException("Invalid start date - must be today or in the future");
            }
            if (level == null) {
                throw new IllegalArgumentException("Course level cannot be null");
            }
        } catch (IllegalArgumentException e) {
            throw new InvalidDataException("Некоректні дані курсу: " + e.getMessage(), e);
        }
    }
    
    public static void validateCourse(Course course) throws InvalidDataException {
        if (course == null) {
            throw new InvalidDataException("Course cannot be null");
        }
        validateCourse(course.name(), course.description(), course.credits(),
                      course.startDate(), course.level());
    }
}