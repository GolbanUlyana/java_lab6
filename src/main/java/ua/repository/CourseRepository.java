package ua.repository;

import java.util.HashMap;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import ua.model.Course;
import ua.model.CourseLevel;
import ua.util.Logger;

public class CourseRepository extends GenericRepository<Course> {
    
    public CourseRepository() {
        super("курси");
    }
    
    // Методи сортування (залишаються без змін)
    public List<Course> sortByCredits(String order) {
        Logger.info("Сортування курсів за кредитами: " + order);
        return sortBy((c1, c2) -> Integer.compare(c1.credits(), c2.credits()), order);
    }
    
    public List<Course> sortByStartDate(String order) {
        Logger.info("Сортування курсів за датою початку: " + order);
        return sortBy(Course::compareByStartDate, order);
    }
    
    // НОВІ МЕТОДИ ПОШУКУ З STREAM API
    
    // Пошук за діапазоном кредитів
    public List<Course> findByCreditsRange(int minCredits, int maxCredits) {
        Logger.info(String.format("Пошук курсів за кредитами від %d до %d", minCredits, maxCredits));
        
        return findAll().stream()
            .filter(course -> course.credits() >= minCredits && course.credits() <= maxCredits)
            .collect(Collectors.toList());
    }
    
    // Пошук за ключовими словами в назві та описі
    public List<Course> findByKeywords(List<String> keywords) {
        Logger.info("Пошук курсів за ключовими словами: " + keywords);
        
        return findAll().stream()
            .filter(course -> keywords.stream()
                .anyMatch(keyword -> course.name().toLowerCase().contains(keyword.toLowerCase()) ||
                                   course.description().toLowerCase().contains(keyword.toLowerCase())))
            .collect(Collectors.toList());
    }
    
    // Пошук курсів за рівнем
    public List<Course> findByLevel(CourseLevel level) {
        Logger.info("Пошук курсів за рівнем: " + level);
        
        return findAll().stream()
            .filter(course -> course.level() == level)
            .collect(Collectors.toList());
    }
    
    // Отримання унікальних рівнів курсів
    public Set<CourseLevel> findUniqueLevels() {
        Logger.info("Отримання унікальних рівнів курсів");
        
        return findAll().stream()
            .map(Course::level)
            .collect(Collectors.toSet());
    }
    
    // Групування за рівнем
    public Map<CourseLevel, List<Course>> groupByLevel() {
        Logger.info("Групування курсів за рівнем");
        
        return findAll().stream()
            .collect(Collectors.groupingBy(Course::level));
    }
    
    // Статистика кредитів
    public Map<String, Object> getCreditsStatistics() {
        Logger.info("Отримання статистики кредитів курсів");
        
        IntSummaryStatistics stats = findAll().stream()
            .mapToInt(Course::credits)
            .summaryStatistics();
        
        Map<String, Object> statistics = new HashMap<>();
        statistics.put("count", stats.getCount());
        statistics.put("min", stats.getMin());
        statistics.put("max", stats.getMax());
        statistics.put("average", stats.getAverage());
        statistics.put("sum", stats.getSum());
        
        return statistics;
    }
    
    // Вивід курсів за рівнем (forEach)
    public void printCoursesByLevel() {
        Logger.info("Вивід курсів за рівнем (forEach)");
        
        groupByLevel().forEach((level, courses) -> {
            System.out.println("   " + level.getUkrainianName() + ":");
            courses.forEach(course -> System.out.println("     - " + course.name() + " (" + course.credits() + " кредитів)"));
        });
    }
    
    // Загальна кількість кредитів всіх курсів (reduce)
    public int getTotalCredits() {
        Logger.info("Розрахунок загальної кількості кредитів всіх курсів");
        
        return findAll().stream()
            .map(Course::credits)
            .reduce(0, Integer::sum);
    }
    
    // Отримання назв всіх курсів (map)
    public List<String> getAllCourseNames() {
        Logger.info("Отримання назв всіх курсів");
        
        return findAll().stream()
            .map(Course::name)
            .collect(Collectors.toList());
    }
    
    // Пошук курсів, що починаються в майбутньому
    public List<Course> findFutureCourses() {
        Logger.info("Пошук майбутніх курсів");
        
        return findAll().stream()
            .filter(course -> course.startDate().isAfter(java.time.LocalDate.now()))
            .collect(Collectors.toList());
    }
    
    // Отримання курсів з найбільшою кількістю кредитів (limit)
    public List<Course> findTopCoursesByCredits(int limit) {
        Logger.info("Отримання топ-" + limit + " курсів за кредитами");
        
        return findAll().stream()
            .sorted((c1, c2) -> Integer.compare(c2.credits(), c1.credits()))
            .limit(limit)
            .collect(Collectors.toList());
    }
}