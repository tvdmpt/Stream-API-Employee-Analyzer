import java.time.LocalDate;

public class Employee {
    private String name;
    private String department;
    private double salary;
    private LocalDate hireDate;
    private double performanceRating;

    public Employee(String name, String department, double salary, LocalDate hireDate, double performanceRating) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.hireDate = hireDate;
        this.performanceRating = performanceRating;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public double getPerformanceRating() {
        return performanceRating;
    }

    @Override
    public String toString() {
        return String.format("Имя: %s | Отдел: %s | Зарплата: %.2f | Дата найма: %s | Рейтинг: %.1f",
                name, department, salary, hireDate, performanceRating);
    }
}