package ua.model;

import java.time.LocalDate;

import ua.exceptions.InvalidDataException;

public record Teacher(
    String firstName,
    String lastName, 
    LocalDate birthDate,
    int experienceYears
) implements Comparable<Teacher> {
    
    // Factory метод
    public static Teacher createTeacher(String firstName, String lastName, 
                                      LocalDate birthDate, int experienceYears) {
        validateData(firstName, lastName, birthDate, experienceYears);
        return new Teacher(firstName, lastName, birthDate, experienceYears);
    }
    
    // Factory метод з InvalidDataException
    public static Teacher createTeacherWithValidation(String firstName, String lastName, 
                                                     LocalDate birthDate, int experienceYears) 
                                                     throws InvalidDataException {
        try {
            validateData(firstName, lastName, birthDate, experienceYears);
            return new Teacher(firstName, lastName, birthDate, experienceYears);
        } catch (IllegalArgumentException e) {
            throw new InvalidDataException("Некоректні дані викладача: " + e.getMessage(), e);
        }
    }
    
    // Валідація
    private static void validateData(String firstName, String lastName, 
                                   LocalDate birthDate, int experienceYears) {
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
    }
    
    // Comparable - сортування за прізвищем та ім'ям
    @Override
    public int compareTo(Teacher other) {
        int lastNameCompare = this.lastName.compareTo(other.lastName);
        if (lastNameCompare != 0) {
            return lastNameCompare;
        }
        return this.firstName.compareTo(other.firstName);
    }
    
    // Додаткові методи для порівняння
    public static int compareByExperience(Teacher t1, Teacher t2) {
        return Integer.compare(t1.experienceYears, t2.experienceYears);
    }
    
    public static int compareByBirthDate(Teacher t1, Teacher t2) {
        return t1.birthDate.compareTo(t2.birthDate);
    }
    
    public static int compareByExperienceDesc(Teacher t1, Teacher t2) {
        return Integer.compare(t2.experienceYears, t1.experienceYears);
    }
    
    // Додаткові методи
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public boolean isExperienced() {
        return experienceYears >= 5;
    }
    
    @Override
    public String toString() {
        return String.format("Викладач: %s %s, досвід: %d років, дата народження: %s", 
                           firstName, lastName, experienceYears, birthDate);
    }
}