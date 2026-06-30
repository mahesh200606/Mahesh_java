import java.util.Scanner;
public class VariableArrayEvenNumbers {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int[] a=new int[s.nextInt()];
        for (int i = 0; i < a.length; i++) {
            a[i] = s.nextInt();
        }
        System.out.print("Even numbers: ");
        for (int number : a) {
            if (number % 2 == 0) {
                System.out.print(number + " ");
            }
        }
    }
}
