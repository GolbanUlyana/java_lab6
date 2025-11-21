package ua.util;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import ua.model.Teacher;

public class TestDataGenerator {
    
    public static List<Teacher> generateLargeTeacherDataset(int size) {
        List<Teacher> teachers = new ArrayList<>();
        Random random = new Random();
        
        for (int i = 0; i < size; i++) {
            int year = 1960 + random.nextInt(40);
            int experience = random.nextInt(40);
            
            String firstName = getRandomFirstName(random);
            String lastName = getRandomLastName(random);
            
            // Використовуємо конструктор без валідації
            Teacher teacher = new Teacher(firstName, lastName, 
                LocalDate.of(year, random.nextInt(12) + 1, random.nextInt(28) + 1),
                experience);
            teachers.add(teacher);
        }
        
        Logger.info("Згенеровано тестовий набір даних: " + teachers.size() + " викладачів");
        return teachers;
    }
    
    private static String getRandomFirstName(Random random) {
        String[] firstNames = {"Іван", "Олена", "Марія", "Андрій", "Наталія", "Олександр", 
                              "Софія", "Дмитро", "Віктор", "Катерина", "Петро", "Юлія",
                              "Анна", "Сергій", "Тетяна", "Михайло", "Ольга", "Василь"};
        return firstNames[random.nextInt(firstNames.length)];
    }
    
    private static String getRandomLastName(Random random) {
        String[] lastNames = {"Петров", "Сидорова", "Коваль", "Мельник", "Шевченко", 
                             "Бондар", "Лисенко", "Ткаченко", "Іваненко", "Павленко",
                             "Коваленко", "Шевчук", "Бойко", "Кравченко", "Олійник"};
        return lastNames[random.nextInt(lastNames.length)];
    }
}