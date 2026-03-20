import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Создание списка сотрудников
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Анна Смирнова", "IT", 120000, LocalDate.of(2023, 5, 10), 4.5));
        employees.add(new Employee("Иван Петров", "IT", 95000, LocalDate.of(2021, 3, 15), 3.2));
        employees.add(new Employee("Мария Иванова", "HR", 85000, LocalDate.of(2023, 8, 20), 4.0));
        employees.add(new Employee("Сергей Козлов", "IT", 110000, LocalDate.of(2022, 11, 1), 4.8));
        employees.add(new Employee("Елена Новикова", "HR", 78000, LocalDate.of(2021, 12, 5), 2.9));
        employees.add(new Employee("Дмитрий Морозов", "Sales", 105000, LocalDate.of(2024, 1, 15), 3.5));
        employees.add(new Employee("Ольга Васильева", "Sales", 92000, LocalDate.of(2023, 6, 25), 3.1));
        employees.add(new Employee("Алексей Федоров", "IT", 88000, LocalDate.of(2021, 9, 12), 3.7));
        employees.add(new Employee("Татьяна Кузнецова", "HR", 82000, LocalDate.of(2024, 2, 28), 4.2));
        employees.add(new Employee("Павел Соколов", "Sales", 98000, LocalDate.of(2022, 7, 19), 3.8));

        System.out.println(" Анализ данных о сотрудниках: \n");

        //  Фильтрация
        System.out.println("1. Фильтрация сотрудников");

        String targetDepartment = "IT";

        double averageSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

        System.out.printf("Средняя зарплата по компании: %.2f\n", averageSalary);
        System.out.printf("Отдел для фильтрации: %s\n\n", targetDepartment);

        List<Employee> filteredEmployees = employees.stream()
                .filter(e -> e.getDepartment().equals(targetDepartment) && e.getSalary() > averageSalary)
                .collect(Collectors.toList());

        System.out.println("Сотрудники отдела " + targetDepartment + " с зарплатой выше средней:");
        if (filteredEmployees.isEmpty()) {
            System.out.println("Таких сотрудников не найдено");
        } else {
            filteredEmployees.forEach(System.out::println);
        }

        //  Группировка
        System.out.println("\n\n2. Группировка по отделам");

        Map<String, Long> countByDepartment = employees.stream()
                .filter(e -> e.getPerformanceRating() > 3.0)
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

        System.out.println("Количество сотрудников с рейтингом выше 3.0 в каждом отделе:");
        if (countByDepartment.isEmpty()) {
            System.out.println("Сотрудников с рейтингом выше 3.0 не найдено");
        } else {
            countByDepartment.forEach((dept, count) ->
                    System.out.println(dept + ": " + count + " сотрудников"));
        }

        //  поиск высшей зп у сотрудников нанятых в последние 2 года
        System.out.println("\n\n3. Поиск сотрудника с наивысшей зарплатой (последние 2 года)");

        LocalDate twoYearsAgo = LocalDate.now().minusYears(2);

        Optional<Employee> highestPaidRecent = employees.stream()
                .filter(e -> e.getHireDate().isAfter(twoYearsAgo))
                .max(Comparator.comparingDouble(Employee::getSalary));

        if (highestPaidRecent.isPresent()) {
            System.out.println("Найден сотрудник:");
            System.out.println(highestPaidRecent.get());
        } else {
            System.out.println("Сотрудников, нанятых в последние 2 года, не найдено");
        }

        //  Агрегация - средняя зарплата по отделам
        System.out.println("\n\n4. Агрегация - средняя зарплата по отделам");

        Map<String, Double> averageSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)));

        System.out.println("Средняя зарплата по отделам:");
        averageSalaryByDept.forEach((dept, avgSalary) ->
                System.out.printf("%s: %.2f\n", dept, avgSalary));

        // Доп статистика
        System.out.println("\n\n5. Дополнительная статистика");

        DoubleSummaryStatistics stats = employees.stream()
                .mapToDouble(Employee::getSalary)
                .summaryStatistics();

        System.out.printf("Общая статистика по зарплатам:\n");
        System.out.printf("Минимальная: %.2f\n", stats.getMin());
        System.out.printf("Максимальная: %.2f\n", stats.getMax());
        System.out.printf("Средняя: %.2f\n", stats.getAverage());
        System.out.printf("Всего сотрудников: %d\n", stats.getCount());

        System.out.println("\n\n Анализ завершен ");
    }
}