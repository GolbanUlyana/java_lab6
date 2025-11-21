package ua.repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import ua.util.Logger;

public class GenericRepository<T> {
    protected final List<T> entities;
    protected final String entityName;
    
    public GenericRepository(String entityName) {
        this.entities = new ArrayList<>();
        this.entityName = entityName;
        Logger.info("Створено репозиторій для: " + entityName);
    }
    
    public void add(T entity) {
        entities.add(entity);
        Logger.info("Додано об'єкт до репозиторію " + entityName + ": " + entity);
    }
    
    public void addAll(Collection<T> entitiesToAdd) {
        entities.addAll(entitiesToAdd);
        Logger.info("Додано " + entitiesToAdd.size() + " об'єктів до репозиторію " + entityName);
    }
    
    public List<T> findAll() {
        return new ArrayList<>(entities);
    }
    
    // Stream API метод для пошуку
    public Stream<T> stream() {
        return entities.stream();
    }
    
    // Паралельний stream
    public Stream<T> parallelStream() {
        return entities.parallelStream();
    }
    
    // Базовий пошук з Predicate
    public List<T> find(Predicate<T> predicate) {
        List<T> result = stream()
            .filter(predicate)
            .collect(Collectors.toList());
        Logger.info("Знайдено " + result.size() + " об'єктів у репозиторії " + entityName);
        return result;
    }
    
    // Пошук з логуванням
    public List<T> findWithLogging(Predicate<T> predicate, String searchDescription) {
        Logger.info("Пошук " + entityName + ": " + searchDescription);
        List<T> result = stream()
            .filter(predicate)
            .collect(Collectors.toList());
        Logger.info("Знайдено " + result.size() + " об'єктів");
        return result;
    }
    
    // Сортування за природним порядком (Comparable)
    public List<T> sortByIdentity(String order) {
        Logger.info("Сортування " + entityName + " за природним порядком: " + order);
        
        List<T> sorted = new ArrayList<>(entities);
        
        if ("asc".equalsIgnoreCase(order)) {
            sorted.sort(null);
            Logger.info("Відсортовано за зростанням (природний порядок)");
        } else if ("desc".equalsIgnoreCase(order)) {
            sorted.sort(Collections.reverseOrder());
            Logger.info("Відсортовано за спаданням (природний порядок)");
        }
        
        return sorted;
    }
    
    // Сортування за довільним компаратором
    public List<T> sortBy(Comparator<T> comparator, String order) {
        Logger.info("Сортування " + entityName + " за спеціальним компаратором: " + order);
        
        List<T> sorted = new ArrayList<>(entities);
        Comparator<T> actualComparator = "desc".equalsIgnoreCase(order) ? 
            comparator.reversed() : comparator;
        
        sorted.sort(actualComparator);
        Logger.info("Відсортовано " + sorted.size() + " об'єктів");
        return sorted;
    }
    
    // Термінальні операції
    public void forEach(Consumer<T> action) {
        Logger.info("Виконання forEach для " + entityName);
        entities.forEach(action);
    }
    
    public <R> List<R> map(Function<T, R> mapper) {
        Logger.info("Виконання map для " + entityName);
        return stream()
            .map(mapper)
            .collect(Collectors.toList());
    }
    
    public Optional<T> reduce(BinaryOperator<T> accumulator) {
        Logger.info("Виконання reduce для " + entityName);
        return stream().reduce(accumulator);
    }
    
    public int size() {
        return entities.size();
    }
    
    public boolean isEmpty() {
        return entities.isEmpty();
    }
    
    public void clear() {
        entities.clear();
        Logger.info("Очищено репозиторій " + entityName);
    }
}