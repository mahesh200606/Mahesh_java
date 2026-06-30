public class UpdateStudentMarks {
    static class Student {
        double marks;
        Student(double m) {
            marks=m;
        }
    }
    static void updateMarks(Student s,double marks) {
        s.marks=marks;
    }
    public static void main(String[] args) {
        Student s=new Student(70);
        updateMarks(s,85);
        System.out.println("Updated marks: "+s.marks);
    }
}
