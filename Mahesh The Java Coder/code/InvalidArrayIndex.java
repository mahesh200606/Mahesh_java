import java.util.Scanner;
public class InvalidArrayIndex {
    public static void main(String[] args) {
        int[] a= {
            10,20,30,40,50
        }
        ;
        Scanner s=new Scanner(System.in);
        try {
            System.out.println(a[s.nextInt()]);
        }
        catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index.");
        }
    }
}
