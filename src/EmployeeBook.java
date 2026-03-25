public class EmployeeBook {
    private final Employee[] employees = new Employee[10];

    // 1. Вывести всех сотрудников (не null)
    public void printAllEmployees() {
        System.out.println("Список всех сотрудников:");
        for (Employee emp : employees) {
            if (emp != null) {
                System.out.println(emp);
            }
        }
    }

    // 2. Средняя зарплата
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

    // 3. Вывести налоги по выбранной схеме
    public void printTaxes(String scheme) {
        System.out.println("Налоги по схеме " + scheme + ":");
        for (Employee emp : employees) {
            if (emp == null) continue;
            int salary = emp.getSalary();
            double tax;
            switch (scheme) {
                case "PROPORTIONAL":
                    tax = salary * 0.13;
                    break;
                case "PROGRESSIVE":
                    if (salary <= 150) tax = salary * 0.13;
                    else if (salary <= 350) tax = salary * 0.17;
                    else tax = salary * 0.21;
                    break;
                default:
                    System.out.println("Неизвестная схема налогообложения");
                    return;
            }
            System.out.printf("%s: %.2f руб.%n", emp.getFullName(), tax);
        }
    }

    // 4. Индексация зарплат сотрудников указанного отдела на заданный процент
    public void indexSalaryByDepartment(int department, double percent) {
        System.out.printf("Индексация зарплат сотрудников отдела %d на %.1f%%%n", department, percent);
        for (Employee emp : employees) {
            if (emp == null) continue;
            if (emp.getDepartment() == department) {
                int newSalary = (int) Math.round(emp.getSalary() * (1 + percent / 100));
                emp.setSalary(newSalary);
                System.out.println("Индексирован: " + emp.getFullName() + " новая зарплата " + newSalary);
            }
            // continue можно и не писать, но для наглядности оставим
        }
    }

    // 5. Найти первого сотрудника отдела с зарплатой выше заданной
    public void findFirstWithSalaryAbove(int department, int minSalary) {
        for (int i = 0; i < employees.length; i++) {
            Employee emp = employees[i];
            if (emp != null && emp.getDepartment() == department && emp.getSalary() > minSalary) {
                System.out.printf("Первый сотрудник отдела %d с зарплатой > %d (позиция %d): ", department, minSalary, i);
                emp.printShortInfo();
                return;
            }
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

    // 7. Проверить наличие сотрудника с такой же зарплатой (equals)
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

    // Дополнительный метод для вывода всех id
    public void printIds() {
        System.out.print("ID всех сотрудников: ");
        for (Employee emp : employees) {
            if (emp != null) System.out.print(emp.getId() + " ");
        }
        System.out.println();
    }
}
