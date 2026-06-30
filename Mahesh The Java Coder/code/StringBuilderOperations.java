import java.util.Scanner;
public class StringBuilderOperations {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        StringBuilder text=new StringBuilder(s.nextLine());
        text.append(s.nextLine());
        int position=Integer.parseInt(s.nextLine());
        text.insert(position,s.nextLine());
        System.out.println(text.reverse());
    }
}
