import java.util.*;
public class SortStudentNames {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=Integer.parseInt(s.nextLine());
        ArrayList<String> names=new ArrayList<>();
        for (int i = 0; i < n; i++) {
            names.add(s.nextLine());
        }
        Collections.sort(names);
        System.out.println(names);
    }
}
