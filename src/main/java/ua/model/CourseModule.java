package ua.model;

import ua.exceptions.InvalidDataException;
import ua.validators.CourseModuleValidator;

public record CourseModule(
    String name,
    String content,
    int durationHours
) implements Comparable<CourseModule> {
    
    // Factory метод
    public static CourseModule createModule(String name, String content, int durationHours) {
        validateData(name, content, durationHours);
        return new CourseModule(name, content, durationHours);
    }
    
    // Factory метод з InvalidDataException
    public static CourseModule createModuleWithValidation(String name, String content, int durationHours) 
                                                         throws InvalidDataException {
        CourseModuleValidator.validateCourseModule(name, content, durationHours);
        return new CourseModule(name, content, durationHours);
    }
    
    // Валідація
    private static void validateData(String name, String content, int durationHours) {
        if (!ua.util.ValidationHelper.isNotEmpty(name)) {
            throw new IllegalArgumentException("Module name cannot be empty");
        }
        if (content == null) {
            throw new IllegalArgumentException("Content cannot be null");
        }
        if (durationHours <= 0 || durationHours > 100) {
            throw new IllegalArgumentException("Duration hours must be between 1 and 100");
        }
    }
    
    // Comparable - сортування за назвою модуля
    @Override
    public int compareTo(CourseModule other) {
        return this.name.compareToIgnoreCase(other.name);
    }
    
    // Додаткові Comparator
    public static java.util.Comparator<CourseModule> BY_DURATION = 
        java.util.Comparator.comparingInt(CourseModule::durationHours);
    
    public static java.util.Comparator<CourseModule> BY_DURATION_DESC = 
        BY_DURATION.reversed();
    
    public static java.util.Comparator<CourseModule> BY_NAME_LENGTH = 
        java.util.Comparator.comparingInt(module -> module.name().length());
    
    // Додаткові методи
    public String getDifficultyLevel() {
        return switch(durationHours) {
            case 1, 2, 3, 4, 5 -> "Легкий";
            case 6, 7, 8, 9, 10 -> "Середній";
            case 11, 12, 13, 14, 15 -> "Складний";
            default -> "Дуже складний";
        };
    }
    
    public boolean hasVideoContent() {
        return content.toLowerCase().contains("відео") || content.toLowerCase().contains("video");
    }
    
    public String getIdentity() {
        return "MODULE_" + name.replace(" ", "_").toUpperCase();
    }
    
    @Override
    public String toString() {
        return String.format("Модуль: %s, тривалість: %d год., рівень: %s", 
                           name, durationHours, getDifficultyLevel());
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CourseModule module = (CourseModule) obj;
        return durationHours == module.durationHours &&
               name.equals(module.name) &&
               content.equals(module.content);
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, content, durationHours);
    }
}