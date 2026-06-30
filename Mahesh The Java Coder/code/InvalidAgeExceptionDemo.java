import java.util.Scanner;
public class InvalidAgeExceptionDemo {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String m) {
            super(m);
        }
    }
    public static void main(String[] args) {
        int age=new Scanner(System.in).nextInt();
        try {
            if(age<18)throw new InvalidAgeException("Age must be at least 18.");
            System.out.println("Valid age.");
        }
        catch(InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}
