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
                new Employee("Лишний Сотрудник Александрович", 1, 200) // 11-й – не влезет
        };

        System.out.println("=== Заполнение EmployeeBook ===");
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

        Employee testEmp = new Employee("Тестовый", 1, 120); // зарплата 120, как у первого
        System.out.println("Есть ли сотрудник с зарплатой 120? " + book.isEmployeePresent(testEmp));
        System.out.println();

        System.out.println("Сотрудник по id 3: " + book.getEmployeeById(3));
        System.out.println("Сотрудник по id 99: " + book.getEmployeeById(99));
        System.out.println();

        book.printIds();
    }
}