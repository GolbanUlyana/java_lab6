package ua.repository;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import ua.model.Student;
import ua.util.Logger;

public class StudentRepository extends GenericRepository<Student> {
    
    public StudentRepository() {
        super("студенти");
    }
    
    // Методи сортування (залишаються без змін)
    public List<Student> sortByEnrollmentDate(String order) {
        Logger.info("Сортування студентів за датою зарахування: " + order);
        return sortBy((s1, s2) -> s1.enrollmentDate().compareTo(s2.enrollmentDate()), order);
    }
    
    public List<Student> sortByEmail(String order) {
        Logger.info("Сортування студентів за email: " + order);
        return sortBy(Student::compareByEmail, order);
    }
    
    // НОВІ МЕТОДИ ПОШУКУ З STREAM API
    
    // Пошук за діапазоном дат зарахування
    public List<Student> findByEnrollmentDateRange(LocalDate from, LocalDate to) {
        Logger.info(String.format("Пошук студентів за датою зарахування від %s до %s", from, to));
        
        return findAll().stream()
            .filter(student -> !student.enrollmentDate().isBefore(from) && 
                              !student.enrollmentDate().isAfter(to))
            .collect(Collectors.toList());
    }
    
    // Пошук за доменом email
    public List<Student> findByEmailDomain(String domain) {
        Logger.info("Пошук студентів за доменом email: " + domain);
        
        return findAll().stream()
            .filter(student -> student.email().toLowerCase().endsWith("@" + domain.toLowerCase()))
            .collect(Collectors.toList());
    }
    
    // Пошук студентів з тривалістю навчання більше ніж
    public List<Student> findByStudyDurationGreaterThan(int months) {
        Logger.info("Пошук студентів з тривалістю навчання більше " + months + " місяців");
        
        return findAll().stream()
            .filter(student -> student.getStudyDurationMonths() > months)
            .collect(Collectors.toList());
    }
    
    // Отримання унікальних років зарахування
    public Set<Integer> findUniqueEnrollmentYears() {
        Logger.info("Отримання унікальних років зарахування студентів");
        
        return findAll().stream()
            .map(student -> student.enrollmentDate().getYear())
            .collect(Collectors.toSet());
    }
    
    // Групування за роком зарахування
    public Map<Integer, List<Student>> groupByEnrollmentYear() {
        Logger.info("Групування студентів за роком зарахування");
        
        return findAll().stream()
            .collect(Collectors.groupingBy(student -> student.enrollmentDate().getYear()));
    }
    
    // Статистика тривалості навчання
    public Map<String, Object> getStudyDurationStatistics() {
        Logger.info("Отримання статистики тривалості навчання студентів");
        
        IntSummaryStatistics stats = findAll().stream()
            .mapToInt(Student::getStudyDurationMonths)
            .summaryStatistics();
        
        Map<String, Object> statistics = new HashMap<>();
        statistics.put("count", stats.getCount());
        statistics.put("min", stats.getMin());
        statistics.put("max", stats.getMax());
        statistics.put("average", stats.getAverage());
        
        return statistics;
    }
    
    // Вивід активних студентів (forEach)
    public void printActiveStudents() {
        Logger.info("Вивід активних студентів (forEach)");
        
        findAll().stream()
            .filter(Student::isActiveStudent)
            .forEach(student -> System.out.println("   - " + student.getFormattedName() + " (" + student.getStudyDurationMonths() + " місяців)"));
    }
    
    // Загальна тривалість навчання всіх студентів (reduce)
    public int getTotalStudyDurationMonths() {
        Logger.info("Розрахунок загальної тривалості навчання всіх студентів");
        
        return findAll().stream()
            .map(Student::getStudyDurationMonths)
            .reduce(0, Integer::sum);
    }
    
    // Отримання email всіх студентів (map)
    public List<String> getAllEmails() {
        Logger.info("Отримання email всіх студентів");
        
        return findAll().stream()
            .map(Student::email)
            .collect(Collectors.toList());
    }
    
    // Пошук студентів за іменем та прізвищем (flatMap для складних умов)
    public List<Student> findByNameParts(List<String> nameParts) {
        Logger.info("Пошук студентів за частинами імені: " + nameParts);
        
        return findAll().stream()
            .filter(student -> nameParts.stream()
                .anyMatch(part -> student.firstName().toLowerCase().contains(part.toLowerCase()) ||
                                 student.lastName().toLowerCase().contains(part.toLowerCase())))
            .collect(Collectors.toList());
    }

    public List<Student> findByLastNamePattern(String ов) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public List<Student> findActiveStudents() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}