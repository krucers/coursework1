import java.util.Objects;

public class Employee {
    private static int nextId = 1;          // статический счётчик id

    private final int id;                   // уникальный идентификатор
    private String fullName;                // Ф.И.О.
    private int department;                 // отдел (1–5)
    private int salary;                     // зарплата (50–450)

    public Employee(String fullName, int department, int salary) {
        this.id = nextId++;
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
    }

    // Геттеры
    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public int getDepartment() { return department; }
    public int getSalary() { return salary; }

    // Сеттеры (только для отдела и зарплаты)
    public void setDepartment(int department) { this.department = department; }
    public void setSalary(int salary) { this.salary = salary; }

    // equals по зарплате (для бухгалтерского учёта)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return salary == employee.salary;
    }

    @Override
    public int hashCode() {
        return Objects.hash(salary);
    }

    // Полная информация о сотруднике
    @Override
    public String toString() {
        return String.format("ID: %d | ФИО: %s | Отдел: %d | Зарплата: %d",
                id, fullName, department, salary);
    }

    // Краткая информация: ФИО + зарплата
    public void printShortInfo() {
        System.out.println(fullName + " | Зарплата: " + salary);
    }
}
