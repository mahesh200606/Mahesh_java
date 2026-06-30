import java.util.Scanner;
public class StudentMarksValidation {
    public static void main(String[] args) {
        double marks=new Scanner(System.in).nextDouble();
        try {
            if(marks<0||marks>100)throw new Exception("Marks must be between 0 and 100.");
            System.out.println("Valid marks: "+marks);
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
