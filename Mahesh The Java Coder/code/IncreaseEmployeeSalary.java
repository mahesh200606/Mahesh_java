public class IncreaseEmployeeSalary {
    static class Employee {
        double salary;
        Employee(double s) {
            salary=s;
        }
    }
    static void increase(Employee e) {
        e.salary*=1.10;
    }
    public static void main(String[] args) {
        Employee e=new Employee(50000);
        increase(e);
        System.out.println("New salary: "+e.salary);
    }
}
