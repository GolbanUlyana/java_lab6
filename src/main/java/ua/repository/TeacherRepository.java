package ua.repository;

import java.util.HashMap;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import ua.model.Teacher;
import ua.util.Logger;

public class TeacherRepository extends GenericRepository<Teacher> {
    
    public TeacherRepository() {
        super("викладачі");
    }
    
    // Методи сортування (залишаються без змін)
    public List<Teacher> sortByExperience(String order) {
        Logger.info("Сортування викладачів за досвідом: " + order);
        return sortBy((t1, t2) -> Integer.compare(t1.experienceYears(), t2.experienceYears()), order);
    }
    
    public List<Teacher> sortByBirthDate(String order) {
        Logger.info("Сортування викладачів за датою народження: " + order);
        return sortBy(Teacher::compareByBirthDate, order);
    }
    
    // НОВІ МЕТОДИ ПОШУКУ З STREAM API
    
    // Пошук за діапазоном досвіду
    public List<Teacher> findByExperienceRange(int minYears, int maxYears) {
        Logger.info(String.format("Пошук викладачів за досвідом від %d до %d років", minYears, maxYears));
        
        return findAll().stream()
            .filter(teacher -> teacher.experienceYears() >= minYears && 
                              teacher.experienceYears() <= maxYears)
            .collect(Collectors.toList());
    }
    
    // Пошук за іменем (case insensitive)
    public List<Teacher> findByFirstName(String firstName) {
        Logger.info("Пошук викладачів за іменем: " + firstName);
        
        return findAll().stream()
            .filter(teacher -> teacher.firstName().equalsIgnoreCase(firstName))
            .collect(Collectors.toList());
    }
    
    // Пошук за прізвищем з використанням шаблону
    public List<Teacher> findByLastNamePattern(String pattern) {
        Logger.info("Пошук викладачів за шаблоном прізвища: " + pattern);
        
        return findAll().stream()
            .filter(teacher -> teacher.lastName().toLowerCase().contains(pattern.toLowerCase()))
            .collect(Collectors.toList());
    }
    
    // Отримання унікальних років досвіду
    public Set<Integer> findUniqueExperienceYears() {
        Logger.info("Отримання унікальних років досвіду викладачів");
        
        return findAll().stream()
            .map(Teacher::experienceYears)
            .collect(Collectors.toSet());
    }
    
    // Групування за досвідом
    public Map<String, List<Teacher>> groupByExperience() {
        Logger.info("Групування викладачів за досвідом");
        
        return findAll().stream()
            .collect(Collectors.groupingBy(teacher -> {
                int exp = teacher.experienceYears();
                if (exp < 5) return "Початківець";
                else if (exp < 15) return "Досвідчений";
                else return "Експерт";
            }));
    }
    
    // Статистика досвіду
    public Map<String, Object> getExperienceStatistics() {
        Logger.info("Отримання статистики досвіду викладачів");
        
        IntSummaryStatistics stats = findAll().stream()
            .mapToInt(Teacher::experienceYears)
            .summaryStatistics();
        
        Map<String, Object> statistics = new HashMap<>();
        statistics.put("count", stats.getCount());
        statistics.put("min", stats.getMin());
        statistics.put("max", stats.getMax());
        statistics.put("average", stats.getAverage());
        statistics.put("sum", stats.getSum());
        
        return statistics;
    }
    
    // Пошук досвідчених викладачів (термінальна операція forEach)
    public void printExperiencedTeachers() {
        Logger.info("Вивід досвідчених викладачів (forEach)");
        
        findAll().stream()
            .filter(Teacher::isExperienced)
            .forEach(teacher -> System.out.println("   - " + teacher.getFullName() + " (" + teacher.experienceYears() + " років досвіду)"));
    }
    
    // Загальна кількість років досвіду (reduce)
    public int getTotalExperienceYears() {
        Logger.info("Розрахунок загальної кількості років досвіду");
        
        return findAll().stream()
            .map(Teacher::experienceYears)
            .reduce(0, Integer::sum);
    }
    
    // Порівняння звичайного та паралельного стріму
public void compareStreamPerformance() {
    Logger.info("Порівняння продуктивності звичайного та паралельного стріму");
    
    List<Teacher> teachers = findAll();
    
    // Звичайний stream
    long startTime = System.nanoTime();
    List<Teacher> streamResult = teachers.stream()
        .filter(Teacher::isExperienced)
        .sorted((t1, t2) -> Integer.compare(t2.experienceYears(), t1.experienceYears()))
        .collect(Collectors.toList());
    long streamTime = System.nanoTime() - startTime;
    
    // Паралельний stream
    startTime = System.nanoTime();
    List<Teacher> parallelResult = teachers.parallelStream()
        .filter(Teacher::isExperienced)
        .sorted((t1, t2) -> Integer.compare(t2.experienceYears(), t1.experienceYears()))
        .collect(Collectors.toList());
    long parallelTime = System.nanoTime() - startTime;
    
    System.out.println("Результати порівняння:");
    System.out.println("   - Звичайний stream: " + streamTime / 1000 + " мікросекунд");
    System.out.println("   - Паралельний stream: " + parallelTime / 1000 + " мікросекунд");
    System.out.println("   - Знайдено досвідчених викладачів: " + streamResult.size());
    
    // ПРОСТИЙ ВИСНОВОК
    if (streamTime < parallelTime) {
        System.out.println("✅ ШВИДШЕ: Звичайний stream");
    } else {
        System.out.println("✅ ШВИДШЕ: Паралельний stream");
    }
}
}