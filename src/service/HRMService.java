package service;

import model.Employee;
import repository.EmployeeRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

// Бизнес-логика работы с сотрудниками
public class HRMService {

    private final EmployeeRepository repository;

    public HRMService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Расчет средней зарплаты
    public double calculateAverageSalary() {
        List<Employee> employees = repository.findAll();

        if (employees.isEmpty()) return 0;

        return employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);
    }

    // Поиск сотрудника с максимальной зарплатой
    public Optional<Employee> findTopPaidEmployee() {
        return repository.findAll().stream()
                .max(Comparator.comparingDouble(Employee::getSalary));
    }

    // Фильтрация сотрудников по должности
    public List<Employee> findByPosition(String position) {
        return repository.findAll().stream()
                .filter(e -> e.getPosition().equalsIgnoreCase(position))
                .toList();
    }
}