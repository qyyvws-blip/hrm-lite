package repository;

import model.Employee;

import java.util.*;

// Класс для хранения и управления сотрудниками в памяти
public class EmployeeRepository {

    // Хранилище сотрудников (ключ — id, значение — объект Employee)
    private final Map<Long, Employee> storage = new HashMap<>();

    // Счётчик для генерации уникального id
    private Long idCounter = 1L;

    // Сохранение нового сотрудника
    public Employee save(Employee employee) {

        // Создаём нового сотрудника с уникальным id
        Employee newEmployee = new Employee(
                idCounter++,
                employee.getName(),
                employee.getPosition(),
                employee.getSalary(),
                employee.getHireDate()
        );

        storage.put(newEmployee.getId(), newEmployee);
        return newEmployee;
    }

    // Получение списка всех сотрудников
    public List<Employee> findAll() {
        return new ArrayList<>(storage.values());
    }

    // Поиск сотрудника по id
    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    // Удаление сотрудника по id
    public void delete(Long id) {
        storage.remove(id);
    }
}