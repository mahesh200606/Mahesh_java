import java.util.Scanner;
public class NumberFormatExceptionDemo {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        try {
            System.out.println(Integer.parseInt(s.nextLine()));
        }
        catch(NumberFormatException e) {
            System.out.println("Invalid integer.");
        }
    }
}
