package ua.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.assertj.core.api.SoftAssertions;
import static org.junit.jupiter.api.Assertions.*;

import ua.model.Course;
import ua.model.CourseLevel;
import ua.repository.CourseRepository;

import java.time.LocalDate;
import java.util.List;

class CourseRepositoryTest {

    private CourseRepository courseRepository;

    @BeforeEach
    void setUp() {
        courseRepository = new CourseRepository();
        
        // Додавання тестових даних
        List<Course> courses = List.of(
            Course.createCourse("Java Програмування", "Основи програмування на Java", 5, 
                              LocalDate.of(2024, 9, 1), CourseLevel.BEGINNER),
            Course.createCourse("Web Розробка", "Сучасна веб-розробка", 6, 
                              LocalDate.of(2024, 10, 1), CourseLevel.INTERMEDIATE),
            Course.createCourse("Data Science", "Аналіз даних з Python", 7, 
                              LocalDate.of(2024, 11, 1), CourseLevel.ADVANCED),
            Course.createCourse("Бази даних", "SQL та робота з базами даних", 4, 
                              LocalDate.of(2024, 8, 15), CourseLevel.INTERMEDIATE)
        );
        
        courseRepository.addAll(courses);
    }

    @Test
    @DisplayName("Тестування пошуку курсів за діапазоном кредитів")
    void testFindByCreditsRange() {
        List<Course> coursesWith5to7Credits = courseRepository.findByCreditsRange(5, 7);
        
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(coursesWith5to7Credits).hasSize(3);
        softly.assertThat(coursesWith5to7Credits).allMatch(c -> 
            c.credits() >= 5 && c.credits() <= 7);
        
        softly.assertAll();
    }

    @Test
    @DisplayName("Тестування пошуку курсів за ключовими словами")
    void testFindByKeywords() {
        List<Course> javaCourses = courseRepository.findByKeywords(List.of("Java", "програмування"));
        
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(javaCourses).hasSize(1);
        softly.assertThat(javaCourses.get(0).name()).isEqualTo("Java Програмування");
        
        softly.assertAll();
    }

    @Test
    @DisplayName("Тестування пошуку курсів за рівнем")
    void testFindByLevel() {
        List<Course> intermediateCourses = courseRepository.findByLevel(CourseLevel.INTERMEDIATE);
        
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(intermediateCourses).hasSize(2);
        softly.assertThat(intermediateCourses).allMatch(c -> c.level() == CourseLevel.INTERMEDIATE);
        
        softly.assertAll();
    }

    @Test
    @DisplayName("Тестування отримання топ-курсів за кредитами")
    void testFindTopCoursesByCredits() {
        List<Course> topCourses = courseRepository.findTopCoursesByCredits(2);
        
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(topCourses).hasSize(2);
        softly.assertThat(topCourses.get(0).credits()).isEqualTo(7); // Data Science
        softly.assertThat(topCourses.get(1).credits()).isEqualTo(6); // Web Розробка
        
        softly.assertAll();
    }
}