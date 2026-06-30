import java.util.*;
public class ArrayElementFrequency {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        Map<Integer,Integer> frequencies=new LinkedHashMap<>();
        for(int i=0; i<n; i++) {
            int x=s.nextInt();
            frequencies.put(x,frequencies.getOrDefault(x,0)+1);
        }
        frequencies.forEach((k,v)->System.out.println(k+" occurs "+v+" time(s)"));
    }
}
