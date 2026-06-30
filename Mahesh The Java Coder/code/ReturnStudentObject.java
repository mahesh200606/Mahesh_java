public class ReturnStudentObject {
    static class Student {
        int id;
        String name;
        Student(int i,String n) {
            id=i;
            name=n;
        }
    }
    static Student createStudent() {
        return new Student(101,"Meena");
    }
    public static void main(String[] args) {
        Student s=createStudent();
        System.out.println(s.id+" "+s.name);
    }
}
