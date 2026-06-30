import java.util.*;
public class ArrayListRemoveDuplicates {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        ArrayList<Integer> list=new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            list.add(s.nextInt());
        }
        list=new ArrayList<>(new LinkedHashSet<>(list));
        System.out.println(list);
    }
}
