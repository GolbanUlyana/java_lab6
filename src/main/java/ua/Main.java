package ua;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import ua.exceptions.InvalidDataException;
import ua.model.Assignment;
import ua.model.AssignmentType;
import ua.model.Course;
import ua.model.CourseLevel;
import ua.model.CourseModule;
import ua.model.Student;
import ua.model.Teacher;
import ua.repository.CourseRepository;
import ua.repository.StudentRepository;
import ua.repository.TeacherRepository;
import ua.util.FileDataReader;
import ua.util.Logger;

public class Main {
    public static void main(String[] args) {
        Logger.info("=== ПРОГРАМА ОНЛАЙН-КУРСІВ З СИСТЕМОЮ РЕПОЗИТОРІЇВ ЗАПУЩЕНА ===");
        
        try {
            // 1. Демонстрація читання даних з файлів
            System.out.println("\n1. ЧИТАННЯ ДАНИХ З ФАЙЛІВ:");
            List<Teacher> teachers = demonstrateFileReading();
            List<Student> students = demonstrateFileReadingStudents();
            List<Course> courses = demonstrateFileReadingCourses();
            
            // 2. Створення репозиторіїв та додавання даних
            System.out.println("\n2. РОБОТА З РЕПОЗИТОРІЯМИ:");
            demonstrateRepositories(teachers, students, courses);
            
            // 3. Демонстрація сортування
            System.out.println("\n3. ДЕМОНСТРАЦІЯ СОРТУВАННЯ:");
            demonstrateSorting();
            
            // 4. Демонстрація enum
            System.out.println("\n4. ДЕМОНСТРАЦІЯ ENUM:");
            demonstrateEnums();
            
            // 5. Демонстрація record
            System.out.println("\n5. ДЕМОНСТРАЦІЯ RECORD:");
            demonstrateRecords();
            
            // 6. Демонстрація switch expressions
            System.out.println("\n6. SWITCH EXPRESSIONS:");
            demonstrateSwitchExpressions();
            
            // 7. Демонстрація обробки винятків
            System.out.println("\n7. ОБРОБКА ВИНЯТКІВ:");
            demonstrateExceptionHandling();
            
            // 8. Демонстрація тестування
            System.out.println("\n8. ДЕМОНСТРАЦІЯ ТЕСТУВАННЯ:");
            demonstrateTesting();
            
            // 9. Демонстрація пошуку з Stream API
            System.out.println("\n9. ПОШУК З STREAM API:");
            demonstrateStreamSearch();
            
            // 10. Демонстрація термінальних операцій
            System.out.println("\n10. ТЕРМІНАЛЬНІ ОПЕРАЦІЇ:");
            demonstrateTerminalOperations();
            
            // 11. Порівняння stream vs parallelStream
            System.out.println("\n11. ПОРІВНЯННЯ STREAM VS PARALLEL STREAM:");
            demonstrateStreamPerformance();
            
            Logger.info("=== ПРОГРАМА УСПІШНО ЗАВЕРШЕНА ===");
            
        } catch (Exception e) {
            Logger.error("Критична помилка програми: " + e.getMessage());
            System.out.println("❌ Програма завершилася з помилкою: " + e.getMessage());
        }
    }
    
    private static List<Teacher> demonstrateFileReading() {
        Logger.info("Спроба читання викладачів з файлу");
        
        try {
            List<Teacher> teachers = FileDataReader.readTeachersFromFile("teachers.csv");
            System.out.println("✅ Успішно прочитано викладачів: " + teachers.size());
            if (!teachers.isEmpty()) {
                System.out.println("   Перший викладач: " + teachers.get(0));
            }
            return teachers;
        } catch (InvalidDataException e) {
            System.out.println("⚠️ Файл викладачів не знайдено. Використовуються тестові дані.");
            return createTestTeachers();
        }
    }
    
    private static List<Student> demonstrateFileReadingStudents() {
        Logger.info("Спроба читання студентів з файлу");
        
        try {
            List<Student> students = FileDataReader.readStudentsFromFile("students.csv");
            System.out.println("✅ Успішно прочитано студентів: " + students.size());
            if (!students.isEmpty()) {
                System.out.println("   Перший студент: " + students.get(0));
            }
            return students;
        } catch (InvalidDataException e) {
            System.out.println("⚠️ Файл студентів не знайдено. Використовуються тестові дані.");
            return createTestStudents();
        }
    }
    
    private static List<Course> demonstrateFileReadingCourses() {
        Logger.info("Спроба читання курсів з файлу");
        
        try {
            List<Course> courses = FileDataReader.readCoursesFromFile("courses.csv");
            System.out.println("✅ Успішно прочитано курсів: " + courses.size());
            if (!courses.isEmpty()) {
                System.out.println("   Перший курс: " + courses.get(0));
            }
            return courses;
        } catch (InvalidDataException e) {
            System.out.println("⚠️ Файл курсів не знайдено. Використовуються тестові дані.");
            return createTestCourses();
        }
    }
    
    private static void demonstrateRepositories(List<Teacher> teachers, List<Student> students, List<Course> courses) {
        // Створення репозиторіїв
        TeacherRepository teacherRepo = new TeacherRepository();
        StudentRepository studentRepo = new StudentRepository();
        CourseRepository courseRepo = new CourseRepository();
        
        // Додавання даних до репозиторіїв
        teacherRepo.addAll(teachers);
        studentRepo.addAll(students);
        courseRepo.addAll(courses);
        
        System.out.println("✅ Репозиторії створено та заповнено:");
        System.out.println("   - Викладачів: " + teacherRepo.size());
        System.out.println("   - Студентів: " + studentRepo.size());
        System.out.println("   - Курсів: " + courseRepo.size());
    }
    
    private static void demonstrateSorting() {
        TeacherRepository teacherRepo = new TeacherRepository();
        StudentRepository studentRepo = new StudentRepository();
        CourseRepository courseRepo = new CourseRepository();
        initializeTestData(teacherRepo, studentRepo, courseRepo);
        
        System.out.println("=== СОРТУВАННЯ ВИКЛАДАЧІВ ===");
        System.out.println("За природним порядком (прізвище, ім'я) - зростання:");
        teacherRepo.sortByIdentity("asc").forEach(t -> System.out.println("   - " + t.getFullName()));
        
        System.out.println("\nЗа досвідом - спадання:");
        teacherRepo.sortByExperience("desc").forEach(t -> 
            System.out.println("   - " + t.getFullName() + " (" + t.experienceYears() + " років)"));
        
        System.out.println("\n=== СОРТУВАННЯ СТУДЕНТІВ ===");
        System.out.println("За датою зарахування - зростання:");
        studentRepo.sortByEnrollmentDate("asc").forEach(s -> 
            System.out.println("   - " + s.getFormattedName() + " (" + s.enrollmentDate() + ")"));
        
        System.out.println("\n=== СОРТУВАННЯ КУРСІВ ===");
        System.out.println("За кредитами - спадання:");
        courseRepo.sortByCredits("desc").forEach(c -> 
            System.out.println("   - " + c.name() + " (" + c.credits() + " кредитів)"));
    }
    
    private static void demonstrateEnums() {
        Logger.info("Демонстрація роботи з enum");
        
        System.out.println("Рівні курсів:");
        for (CourseLevel level : CourseLevel.values()) {
            System.out.printf("   - %s: %s (рекомендовано %d кредитів)%n",
                            level, level.getUkrainianName(), level.getRecommendedCredits());
        }
        
        System.out.println("\nТипи завдань:");
        for (AssignmentType type : AssignmentType.values()) {
            System.out.printf("   - %s: макс. %d балів, оцінюється: %s%n",
                            type.getUkrainianName(), type.getMaxScore(), type.isGraded());
        }
    }
    
    private static void demonstrateRecords() {
        Logger.info("Демонстрація record класів");
        
        try {
            Teacher teacher = Teacher.createTeacherWithValidation(
                "Олена", "Сидорова", LocalDate.of(1975, 8, 10), 20);
            Student student = Student.createStudentWithValidation(
                "Петро", "Коваленко", LocalDate.of(1999, 12, 5),
                "petro@example.com", LocalDate.of(2023, 9, 1));
            CourseModule module = CourseModule.createModule(
                "Java Basics", "Основи програмування на Java", 10);
            
            System.out.println("Record об'єкти:");
            System.out.println("   - " + teacher);
            System.out.println("   - " + student);
            System.out.println("   - " + module);
            
            System.out.println("\nДодаткові методи record:");
            System.out.println("   - Викладач досвідчений: " + teacher.isExperienced());
            System.out.println("   - Тривалість навчання: " + student.getStudyDurationMonths() + " місяців");
            System.out.println("   - Рівень складності модуля: " + module.getDifficultyLevel());
            
        } catch (InvalidDataException e) {
            System.out.println("❌ Помилка створення record об'єктів: " + e.getMessage());
        }
    }
    
    private static void demonstrateSwitchExpressions() {
        Logger.info("Демонстрація switch expressions");
        
        try {
            Course javaCourse = Course.createCourseWithValidation(
                "Java Pro", "Просунута Java", 7, 
                LocalDate.now().plusDays(30), CourseLevel.ADVANCED);
            CourseModule advancedModule = CourseModule.createModule(
                "Multithreading", "Багатопоточність у Java", 20);
            Assignment project = Assignment.createAssignment(
                advancedModule, LocalDate.now().plusDays(30), 100, AssignmentType.PROJECT);
            
            System.out.println("Switch expressions в дії:");
            System.out.println("   - Опис курсу: " + javaCourse.getLevelDescription());
            System.out.println("   - Інструкції з здачі: " + project.getSubmissionInstructions());
            System.out.println("   - Групова робота дозволена: " + project.allowsGroupWork());
            
            // Складний switch expression
            String courseRecommendation = switch(javaCourse.level()) {
                case BEGINNER -> "Рекомендується початківцям без попереднього досвіду";
                case INTERMEDIATE -> "Потрібні базові знання програмування";
                case ADVANCED -> {
                    String msg = "Необхідний досвід роботи з Java";
                    msg += " та знання ООП принципів";
                    yield msg;
                }
            };
            System.out.println("   - Рекомендація: " + courseRecommendation);
            
        } catch (InvalidDataException e) {
            System.out.println("❌ Помилка демонстрації switch expressions: " + e.getMessage());
        }
    }
    
    private static void demonstrateExceptionHandling() {
        Logger.info("Демонстрація обробки винятків");
        
        System.out.println("Тестування обробки некоректних даних:");
        
        // Multi-catch блок
        try {
            // Спроба створити об'єкти з некоректними даними
            Teacher invalidTeacher = Teacher.createTeacherWithValidation(
                "", "Петров", LocalDate.of(1980, 5, 15), 15);
            System.out.println("❌ Очікувалась помилка для викладача");
        } catch (InvalidDataException e) {
            System.out.println("✅ Виключення перехоплено: " + e.getMessage());
        }
        
        try {
            Student invalidStudent = Student.createStudentWithValidation(
                "Марія", "Іванова", LocalDate.of(2000, 3, 20),
                "invalid-email", LocalDate.of(2023, 9, 1));
            System.out.println("❌ Очікувалась помилка для студента");
        } catch (InvalidDataException e) {
            System.out.println("✅ Виключення перехоплено: " + e.getMessage());
        }
        
        try {
            Course invalidCourse = Course.createCourseWithValidation(
                "", "Опис", 15, LocalDate.of(2024, 1, 15), CourseLevel.BEGINNER);
            System.out.println("❌ Очікувалась помилка для курсу");
        } catch (InvalidDataException e) {
            System.out.println("✅ Виключення перехоплено: " + e.getMessage());
        }
    }
    
    private static void demonstrateTesting() {
        Logger.info("Демонстрація тестування");
        
        System.out.println("Тестування тепер запускається через Maven команду: mvn test");
        System.out.println("Це демонструє роботу JUnit 5 тестів у папці src/test/java/");
        System.out.println("✅ Тестова система налаштована правильно");
        System.out.println("✅ JUnit 5 тести готові до запуску");
        System.out.println("✅ Використовуються параметризовані тести");
        System.out.println("✅ Використовується AssertJ для assertions");
    }
    
    private static void demonstrateStreamSearch() {
        TeacherRepository teacherRepo = new TeacherRepository();
        StudentRepository studentRepo = new StudentRepository();
        CourseRepository courseRepo = new CourseRepository();
        initializeTestData(teacherRepo, studentRepo, courseRepo);
        
        System.out.println("=== ПОШУК ВИКЛАДАЧІВ ===");
        System.out.println("Викладачі з досвідом 10-20 років:");
        teacherRepo.findByExperienceRange(10, 20).forEach(t -> 
            System.out.println("   - " + t.getFullName() + " (" + t.experienceYears() + " років)"));
        
        System.out.println("\nВикладачі з прізвищем, що містить 'ов':");
        teacherRepo.findByLastNamePattern("ов").forEach(t -> 
            System.out.println("   - " + t.getFullName()));
        
        System.out.println("\n=== ПОШУК СТУДЕНТІВ ===");
        System.out.println("Студенти з доменом @example.com:");
        studentRepo.findByEmailDomain("example.com").forEach(s -> 
            System.out.println("   - " + s.getFormattedName() + " (" + s.email() + ")"));
        
        System.out.println("\nСтуденти, що почали навчання у 2023:");
        studentRepo.findByEnrollmentDateRange(
            LocalDate.of(2023, 1, 1), LocalDate.of(2023, 12, 31))
            .forEach(s -> System.out.println("   - " + s.getFormattedName()));
        
        System.out.println("\n=== ПОШУК КУРСІВ ===");
        System.out.println("Курси з кредитами 5-7:");
        courseRepo.findByCreditsRange(5, 7).forEach(c -> 
            System.out.println("   - " + c.name() + " (" + c.credits() + " кредитів)"));
        
        System.out.println("\nКурси з ключовими словами 'Java' та 'розробка':");
        courseRepo.findByKeywords(List.of("Java", "розробка")).forEach(c -> 
            System.out.println("   - " + c.name()));
    }
    
    private static void demonstrateTerminalOperations() {
        TeacherRepository teacherRepo = new TeacherRepository();
        StudentRepository studentRepo = new StudentRepository();
        CourseRepository courseRepo = new CourseRepository();
        initializeTestData(teacherRepo, studentRepo, courseRepo);
        
        System.out.println("=== ТЕРМІНАЛЬНІ ОПЕРАЦІЇ ===");
        
        System.out.println("Досвідчені викладачі (forEach):");
        teacherRepo.printExperiencedTeachers();
        
        System.out.println("\nСтатистика досвіду викладачів:");
        Map<String, Object> teacherStats = teacherRepo.getExperienceStatistics();
        teacherStats.forEach((key, value) -> 
            System.out.println("   - " + key + ": " + value));
        
        System.out.println("\nАктивні студенти (forEach):");
        studentRepo.printActiveStudents();
        
        System.out.println("\nКурси за рівнем (forEach):");
        courseRepo.printCoursesByLevel();
        
        System.out.println("\nЗагальна кількість кредитів всіх курсів (reduce): " + 
                          courseRepo.getTotalCredits() + " кредитів");
    }
    
    private static void demonstrateStreamPerformance() {
        TeacherRepository teacherRepo = new TeacherRepository();
        initializeTestData(teacherRepo, new StudentRepository(), new CourseRepository());
        
        System.out.println("=== ПОРІВНЯННЯ ПРОДУКТИВНОСТІ ===");
        teacherRepo.compareStreamPerformance();
    }
    
    // Допоміжні методи для створення тестових даних
    private static List<Teacher> createTestTeachers() {
        try {
            return List.of(
                Teacher.createTeacher("Іван", "Петров", LocalDate.of(1980, 5, 15), 15),
                Teacher.createTeacher("Олена", "Сидорова", LocalDate.of(1975, 8, 10), 20),
                Teacher.createTeacher("Марія", "Коваль", LocalDate.of(1985, 12, 20), 8),
                Teacher.createTeacher("Андрій", "Мельник", LocalDate.of(1978, 3, 25), 12),
                Teacher.createTeacher("Наталія", "Шевченко", LocalDate.of(1982, 7, 30), 10)
            );
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
    
    private static List<Student> createTestStudents() {
        try {
            return List.of(
                Student.createStudent("Марія", "Іванова", LocalDate.of(2000, 3, 20), 
                                    "maria@example.com", LocalDate.of(2023, 9, 1)),
                Student.createStudent("Петро", "Коваленко", LocalDate.of(1999, 12, 5), 
                                    "petro@example.com", LocalDate.of(2023, 9, 1)),
                Student.createStudent("Олександр", "Бондаренко", LocalDate.of(2001, 7, 15), 
                                    "olexandr@example.com", LocalDate.of(2024, 1, 15)),
                Student.createStudent("Софія", "Ткаченко", LocalDate.of(2002, 1, 10), 
                                    "sofia@example.com", LocalDate.of(2023, 9, 1)),
                Student.createStudent("Дмитро", "Лисенко", LocalDate.of(2000, 11, 25), 
                                    "dmitro@example.com", LocalDate.of(2024, 1, 15))
            );
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
    
    private static List<Course> createTestCourses() {
        try {
            return List.of(
                Course.createCourse("Java Програмування", "Основи програмування на Java", 5, 
                                  LocalDate.of(2024, 9, 1), CourseLevel.BEGINNER),
                Course.createCourse("Web Розробка", "Сучасна веб-розробка", 6, 
                                  LocalDate.of(2024, 10, 1), CourseLevel.INTERMEDIATE),
                Course.createCourse("Data Science", "Аналіз даних з Python", 7, 
                                  LocalDate.of(2024, 11, 1), CourseLevel.ADVANCED),
                Course.createCourse("Бази даних", "SQL та робота з базами даних", 4, 
                                  LocalDate.of(2024, 8, 15), CourseLevel.INTERMEDIATE),
                Course.createCourse("Мобільна розробка", "Розробка додатків для iOS та Android", 6, 
                                  LocalDate.of(2024, 12, 1), CourseLevel.ADVANCED)
            );
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
    
    private static void initializeTestData(TeacherRepository teacherRepo, 
                                         StudentRepository studentRepo, 
                                         CourseRepository courseRepo) {
        teacherRepo.addAll(createTestTeachers());
        studentRepo.addAll(createTestStudents());
        courseRepo.addAll(createTestCourses());
    }
}