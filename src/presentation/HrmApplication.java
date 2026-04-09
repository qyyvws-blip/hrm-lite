package presentation;

import model.Employee;
import repository.EmployeeRepository;
import service.HRMService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

// Главный класс приложения — точка входа
public class HrmApplication {

    public static void main(String[] args) {

        // Инициализация слоёв приложения
        EmployeeRepository repository = new EmployeeRepository();
        HRMService service = new HRMService(repository);

        // Scanner для ввода данных с консоли
        Scanner scanner = new Scanner(System.in);

        // Бесконечный цикл для работы меню
        while (true) {
            System.out.println("\n=== HRM System Menu ===");
            System.out.println("1. Show all employees");
            System.out.println("2. Add employee");
            System.out.println("3. Delete employee");
            System.out.println("4. Find employee by ID");
            System.out.println("5. Show statistics");
            System.out.println("6. Exit");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // очистка буфера после nextInt()

            switch (choice) {

                // Вывод всех сотрудников
                case 1 -> {
                    List<Employee> employees = repository.findAll();

                    if (employees.isEmpty()) {
                        System.out.println("No employees found");
                    } else {
                        employees.forEach(System.out::println);
                    }
                }

                // Добавление нового сотрудника
                case 2 -> {
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter position: ");
                    String position = scanner.nextLine();

                    System.out.print("Enter salary: ");
                    double salary = scanner.nextDouble();
                    scanner.nextLine();

                    // Создание объекта без id (генерируется в repository)
                    Employee employee = new Employee(
                            null,
                            name,
                            position,
                            salary,
                            LocalDate.now()
                    );

                    Employee saved = repository.save(employee);
                    System.out.println("Employee added with ID: " + saved.getId());
                }

                // Удаление сотрудника по id
                case 3 -> {
                    System.out.print("Enter ID to delete: ");
                    Long id = scanner.nextLong();
                    repository.delete(id);
                    System.out.println("Employee deleted");
                }

                // Поиск сотрудника по id
                case 4 -> {
                    System.out.print("Enter ID: ");
                    Long id = scanner.nextLong();

                    Optional<Employee> employee = repository.findById(id);

                    // Обработка Optional вместо null
                    employee.ifPresentOrElse(
                            System.out::println,
                            () -> System.out.println("Employee not found")
                    );
                }

                // Вывод статистики
                case 5 -> {
                    double avg = service.calculateAverageSalary();
                    System.out.println("Average salary: " + avg);

                    Optional<Employee> top = service.findTopPaidEmployee();
                    top.ifPresent(e -> System.out.println("Top employee: " + e));
                }

                // Выход из программы
                case 6 -> {
                    System.out.println("Goodbye!");
                    return;
                }

                // Обработка неверного ввода
                default -> System.out.println("Invalid option");
            }
        }
    }
}
