package ua.model;

import java.time.LocalDate;

import ua.exceptions.InvalidDataException;
import ua.util.Utils;

public record Student(
    String firstName,
    String lastName,
    LocalDate birthDate,
    String email,
    LocalDate enrollmentDate
) implements Comparable<Student> {
    
    // Factory метод
    public static Student createStudent(String firstName, String lastName, LocalDate birthDate,
                                      String email, LocalDate enrollmentDate) {
        validateData(firstName, lastName, birthDate, email, enrollmentDate);
        return new Student(firstName, lastName, birthDate, email, enrollmentDate);
    }
    
    // Factory метод з InvalidDataException
    public static Student createStudentWithValidation(String firstName, String lastName, LocalDate birthDate,
                                                    String email, LocalDate enrollmentDate) 
                                                    throws InvalidDataException {
        try {
            validateData(firstName, lastName, birthDate, email, enrollmentDate);
            return new Student(firstName, lastName, birthDate, email, enrollmentDate);
        } catch (IllegalArgumentException e) {
            throw new InvalidDataException("Некоректні дані студента: " + e.getMessage(), e);
        }
    }
    
    // Валідація
    private static void validateData(String firstName, String lastName, LocalDate birthDate,
                                   String email, LocalDate enrollmentDate) {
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
    }
    
    // Comparable - сортування за прізвищем та ім'ям
    @Override
    public int compareTo(Student other) {
        int lastNameCompare = this.lastName.compareTo(other.lastName);
        if (lastNameCompare != 0) {
            return lastNameCompare;
        }
        return this.firstName.compareTo(other.firstName);
    }
    
    // Додаткові методи для порівняння
    public static int compareByEnrollmentDate(Student s1, Student s2) {
        return s1.enrollmentDate.compareTo(s2.enrollmentDate);
    }
    
    public static int compareByBirthDate(Student s1, Student s2) {
        return s1.birthDate.compareTo(s2.birthDate);
    }
    
    public static int compareByEmail(Student s1, Student s2) {
        return s1.email.compareTo(s2.email);
    }
    
    public static int compareByStudyDuration(Student s1, Student s2) {
        return Integer.compare(s1.getStudyDurationMonths(), s2.getStudyDurationMonths());
    }
    
    // Додаткові методи
    public String getFormattedName() {
        return Utils.formatName(firstName, lastName);
    }
    
    public int getStudyDurationMonths() {
        return java.time.Period.between(enrollmentDate, java.time.LocalDate.now()).getMonths();
    }
    
    public boolean isActiveStudent() {
        return getStudyDurationMonths() < 24;
    }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    @Override
    public String toString() {
        return String.format("Студент: %s %s, email: %s, дата зарахування: %s", 
                           firstName, lastName, email, enrollmentDate);
    }
}