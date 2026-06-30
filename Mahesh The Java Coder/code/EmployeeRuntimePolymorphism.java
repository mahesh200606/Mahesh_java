public class EmployeeRuntimePolymorphism {
    static class Employee {
        void work() {
            System.out.println("Employee works");
        }
    }
    static class Manager extends Employee {
        @Override void work() {
            System.out.println("Manager manages the team");
        }
    }
    static class Developer extends Employee {
        @Override void work() {
            System.out.println("Developer writes code");
        }
    }
    public static void main(String[] args) {
        Employee employee = new Manager();
        employee.work();
        employee = new Developer();
        employee.work();
    }
}
