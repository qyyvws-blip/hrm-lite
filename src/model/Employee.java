package model;

import java.time.LocalDate;

// Модель сотрудника системы
public class Employee {

    // Уникальный идентификатор сотрудника
    private Long id;

    // Имя сотрудника
    private String name;

    // Должность (например: Developer, Manager)
    private String position;

    // Заработная плата
    private double salary;

    // Дата приема на работу
    private LocalDate hireDate;

    // Конструктор с базовой валидацией входных данных
    public Employee(Long id, String name, String position, double salary, LocalDate hireDate) {

        // Проверка, что имя не пустое
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        // Проверка, что зарплата не отрицательная
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }

        this.id = id;
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    public Long getId() { return id; }

    public String getName() { return name; }

    public String getPosition() { return position; }

    public double getSalary() { return salary; }

    public LocalDate getHireDate() { return hireDate; }

    // Переопределение метода для удобного вывода в консоль
    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", position='" + position + '\'' +
                ", salary=" + salary +
                ", hireDate=" + hireDate +
                '}';
    }
}