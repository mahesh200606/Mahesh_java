import java.util.Scanner;
public class MultipleExceptions {
    public static void main(String[] args) {
        int[] a= {
            10,20,30,40,50
        }
        ;
        Scanner s=new Scanner(System.in);
        try {
            int index=s.nextInt(), divisor=s.nextInt();
            System.out.println(a[index]/divisor);
        }
        catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index.");
        }
        catch(ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }
    }
}
