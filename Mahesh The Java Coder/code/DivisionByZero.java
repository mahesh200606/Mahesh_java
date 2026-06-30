import java.util.Scanner;
public class DivisionByZero {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        try {
            int a=s.nextInt(),b=s.nextInt();
            System.out.println(a/b);
        }
        catch(ArithmeticException e) {
            System.out.println("Denominator cannot be zero.");
        }
    }
}
