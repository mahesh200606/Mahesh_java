import java.util.Scanner;
public class FinallyBlockDemo {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        try {
            System.out.println(s.nextInt()/s.nextInt());
        }
        catch(ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }
        finally {
            System.out.println("Division attempt completed.");
        }
    }
}
