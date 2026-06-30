import java.util.*;
public class MergeAndSortArrays {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt(),m=s.nextInt();
        int[] result=new int[n+m];
        for (int i = 0; i < n + m; i++) {
            result[i] = s.nextInt();
        }
        Arrays.sort(result);
        System.out.println(Arrays.toString(result));
    }
}
