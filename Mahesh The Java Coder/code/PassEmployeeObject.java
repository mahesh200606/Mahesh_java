public class PassEmployeeObject {
    static class Employee {
        int empId;
        String name;
        double salary;
        Employee(int id, String name, double salary) {
            empId=id;
            this.name=name;
            this.salary=salary;
        }
    }
    static void display(Employee e) {
        System.out.println(e.empId + " " + e.name + " " + e.salary);
    }
    public static void main(String[] args) {
        display(new Employee(1, "Ravi", 45000));
    }
}
