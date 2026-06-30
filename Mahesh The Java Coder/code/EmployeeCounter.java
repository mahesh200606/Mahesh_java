public class EmployeeCounter {
    static class Employee {
        String name;
        double salary;
        static int totalEmployees;
        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
            totalEmployees++;
        }
        void display() {
            System.out.println(name + " - " + salary);
        }
        static void displayTotalEmployees() {
            System.out.println("Total employees: " + totalEmployees);
        }
    }
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee("Arun", 30000), new Employee("Bina", 35000), new Employee("Charan", 40000)
        }
        ;
        for (Employee e : employees) e.display();
        Employee.displayTotalEmployees();
    }
}
