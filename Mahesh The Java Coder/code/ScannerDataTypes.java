import java.util.Scanner;
public class ScannerDataTypes {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Integer: ");
        int i = s.nextInt();
        System.out.print("Float: ");
        float f = s.nextFloat();
        System.out.print("Double: ");
        double d = s.nextDouble();
        System.out.print("Character: ");
        char c = s.next().charAt(0);
        System.out.print("Boolean: ");
        boolean b = s.nextBoolean();
        s.nextLine();
        System.out.print("String: ");
        String text = s.nextLine();
        System.out.println("Integer = " + i + "\nFloat = " + f + "\nDouble = " + d + "\nCharacter = " + c + "\nBoolean = " + b + "\nString = " + text);
    }
}
