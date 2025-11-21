package ua.validators;

import ua.exceptions.InvalidDataException;
import ua.model.CourseModule;

public class CourseModuleValidator {
    
    public static void validateCourseModule(String name, String content, int durationHours) 
                                          throws InvalidDataException {
        try {
            if (!ua.util.ValidationHelper.isNotEmpty(name)) {
                throw new IllegalArgumentException("Module name cannot be empty");
            }
            if (content == null) {
                throw new IllegalArgumentException("Content cannot be null");
            }
            if (durationHours <= 0 || durationHours > 100) {
                throw new IllegalArgumentException("Duration hours must be between 1 and 100");
            }
        } catch (IllegalArgumentException e) {
            throw new InvalidDataException("Некоректні дані модуля: " + e.getMessage(), e);
        }
    }
    
    public static void validateCourseModule(CourseModule module) throws InvalidDataException {
        if (module == null) {
            throw new InvalidDataException("Module cannot be null");
        }
        validateCourseModule(module.name(), module.content(), module.durationHours());
    }
}