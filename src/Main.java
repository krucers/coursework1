import java.util.Arrays;
import java.util.Objects;
public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        // Создаём 11 сотрудников (один не поместится)
        Employee[] employees = new Employee[]{
                new Employee("Иванов Иван Иванович", 1, 120),
                new Employee("Петров Пётр Петрович", 2, 250),
                new Employee("Сидоров Сидор Сидорович", 3, 380),
                new Employee("Кузнецова Анна Михайловна", 1, 95),
                new Employee("Смирнов Алексей Викторович", 4, 410),
                new Employee("Васильева Елена Дмитриевна", 2, 170),
                new Employee("Михайлов Дмитрий Сергеевич", 3, 280),
                new Employee("Фёдорова Ольга Николаевна", 5, 65),
                new Employee("Николаев Игорь Андреевич", 4, 320),
                new Employee("Алексеева Татьяна Павловна", 5, 450),
                new Employee("Смирнов Егор Александрович", 1, 200) // 11-й – не влезет
        };

        System.out.println("=== Заполнение Книга сотрудников ===");
        for (Employee e : employees) {
            book.addEmployee(e);
        }
        System.out.println();

        // Проверка всех методов
        book.printAllEmployees();
        System.out.println();

        System.out.println("Средняя зарплата: " + book.averageSalary());
        System.out.println();

        book.printTaxes("PROPORTIONAL");
        System.out.println();
        book.printTaxes("PROGRESSIVE");
        System.out.println();

        book.indexSalaryByDepartment(1, 10);
        System.out.println();

        book.findFirstWithSalaryAbove(2, 200);
        System.out.println();

        book.printFirstBelowSalary(150, 3);
        System.out.println();

        Employee testEmp = new Employee("Тестовый", 1, 120); // зарплата 120, как у первого сотрудника
        System.out.println("Есть ли сотрудник с зарплатой 120? " + book.isEmployeePresent(testEmp));
        System.out.println();

        System.out.println("Сотрудник по id 3: " + book.getEmployeeById(3));
        System.out.println("Сотрудник по id 99: " + book.getEmployeeById(99));
        System.out.println();

        book.printIds();
    }
}
// Класс сотрудника
class Employee {
    private static int nextId = 1;  // статический счетчик для генерации id

    private final int id;            // уникальный идентификатор
    private String fullName;         // полное имя
    private int department;          // отдел (1–5)
    private int salary;              // зарплата (50–450)

    public Employee(String fullName, int department, int salary) {
        this.id = nextId++;
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
    }

    // Геттеры для всех полей
    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public int getDepartment() { return department; }
    public int getSalary() { return salary; }

    // Сеттеры только для отдела и зарплаты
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

    // Краткая информация: ФИО и зарплата
    public void printShortInfo() {
        System.out.println(fullName + " | Зарплата: " + salary);
    }
}

// Класс для хранения сотрудников (максимум 10)
class EmployeeBook {
    private final Employee[] employees = new Employee[10];

    // 1. Получить список всех сотрудников (вывести в консоль)
    public void printAllEmployees() {
        System.out.println("Список всех сотрудников:");
        for (Employee emp : employees) {
            if (emp != null) {
                System.out.println(emp);
            }
        }
    }

    // 2. Подсчитать среднее значение зарплат
    public double averageSalary() {
        int sum = 0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp != null) {
                sum += emp.getSalary();
                count++;
            }
        }
        return count == 0 ? 0 : (double) sum / count;
    }

    // 3. Вывести налоги для каждого сотрудника по выбранной схеме
    public void printTaxes(String scheme) {
        System.out.println("Налоги по схеме " + scheme + ":");
        for (Employee emp : employees) {
            if (emp == null) continue;
            int salary = emp.getSalary();
            double tax = 0;
            switch (scheme) {
                case "PROPORTIONAL":
                    tax = salary * 0.13;
                    break;
                case "PROGRESSIVE":
                    if (salary <= 150) {
                        tax = salary * 0.13;
                    } else if (salary <= 350) {
                        tax = salary * 0.17;
                    } else {
                        tax = salary * 0.21;
                    }
                    break;
                default:
                    System.out.println("Неизвестная схема налогообложения");
                    return;
            }
            System.out.printf("%s: %.2f руб.%n", emp.getFullName(), tax);
        }
    }

    // 4. Проиндексировать зарплату сотрудников указанного отдела на заданный процент
    public void indexSalaryByDepartment(int department, double percent) {
        System.out.printf("Индексация зарплат сотрудников отдела %d на %.1f%%%n", department, percent);
        for (Employee emp : employees) {
            if (emp == null) continue;
            if (emp.getDepartment() == department) {
                int newSalary = (int) Math.round(emp.getSalary() * (1 + percent / 100));
                emp.setSalary(newSalary);
                System.out.println("Индексирован: " + emp.getFullName() + " новая зарплата " + newSalary);
            } else {
                continue; // явный continue, можно и без него
            }
        }
    }

    // 5. Найти первого сотрудника отдела с зарплатой выше заданной
    public void findFirstWithSalaryAbove(int department, int minSalary) {
        int index = 0;
        for (Employee emp : employees) {
            if (emp != null && emp.getDepartment() == department && emp.getSalary() > minSalary) {
                System.out.printf("Первый сотрудник отдела %d с зарплатой > %d (позиция %d): ", department, minSalary, index);
                emp.printShortInfo();
                return;
            }
            index++;
        }
        System.out.println("Сотрудник не найден");
    }

    // 6. Вывести первые employeeNumber сотрудников с зарплатой ниже wage
    public void printFirstBelowSalary(int wage, int employeeNumber) {
        int found = 0;
        int i = 0;
        while (i < employees.length && found < employeeNumber) {
            Employee emp = employees[i];
            if (emp != null && emp.getSalary() < wage) {
                System.out.print((found + 1) + ". ");
                emp.printShortInfo();
                found++;
            }
            i++;
        }
        if (found == 0) System.out.println("Сотрудники с зарплатой ниже " + wage + " не найдены");
    }

    // 7. Проверить, есть ли сотрудник с такой же зарплатой (по equals)
    public boolean isEmployeePresent(Employee employee) {
        for (Employee emp : employees) {
            if (emp != null && emp.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    // 8. Добавить сотрудника в первую свободную ячейку
    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                System.out.println("Добавлен сотрудник " + employee.getFullName() + " на позицию " + i);
                return true;
            }
        }
        System.out.println("Не удалось добавить сотрудника " + employee.getFullName() + " (нет свободных мест)");
        return false;
    }

    // 9. Получить сотрудника по id
    public Employee getEmployeeById(int id) {
        for (Employee emp : employees) {
            if (emp != null && emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }

    // Дополнительный метод для вывода всех id (для наглядности)
    public void printIds() {
        System.out.print("ID всех сотрудников: ");
        for (Employee emp : employees) {
            if (emp != null) System.out.print(emp.getId() + " ");
        }
        System.out.println();
    }
}