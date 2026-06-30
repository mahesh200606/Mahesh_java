public class PassStudentObject {
    static class Student {
        int id;
        String name;
        Student(int id, String name) {
            this.id=id;
            this.name=name;
        }
    }
    static void display(Student s) {
        System.out.println("ID: " + s.id + ", Name: " + s.name);
    }
    public static void main(String[] args) {
        display(new Student(101, "Anu"));
    }
}
