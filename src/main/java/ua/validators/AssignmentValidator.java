package ua.validators;

import java.time.LocalDate;

import ua.exceptions.InvalidDataException;
import ua.model.Assignment;
import ua.model.AssignmentType;
import ua.model.CourseModule;

public class AssignmentValidator {
    
    public static void validateAssignment(CourseModule module, LocalDate dueDate, 
                                        int maxScore, AssignmentType type) 
                                        throws InvalidDataException {
        try {
            if (module == null) {
                throw new IllegalArgumentException("Module cannot be null");
            }
            if (dueDate == null || dueDate.isBefore(LocalDate.now())) {
                throw new IllegalArgumentException("Invalid due date - must be today or in the future");
            }
            if (maxScore <= 0 || maxScore > 100) {
                throw new IllegalArgumentException("Max score must be between 1 and 100");
            }
            if (type == null) {
                throw new IllegalArgumentException("Assignment type cannot be null");
            }
        } catch (IllegalArgumentException e) {
            throw new InvalidDataException("Некоректні дані завдання: " + e.getMessage(), e);
        }
    }
    
    public static void validateAssignment(Assignment assignment) throws InvalidDataException {
        if (assignment == null) {
            throw new InvalidDataException("Assignment cannot be null");
        }
        validateAssignment(assignment.module(), assignment.dueDate(), 
                          assignment.maxScore(), assignment.type());
    }
}