import java.util.*;
public class IntegerArrayStatistics {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int[] a=new int[10];
        int sum=0,min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;
        for(int i=0; i<a.length; i++) {
            a[i]=s.nextInt();
            sum+=a[i];
            min=Math.min(min,a[i]);
            max=Math.max(max,a[i]);
        }
        System.out.println(Arrays.toString(a));
        System.out.println("Sum: "+sum+"\nSmallest: "+min+"\nLargest: "+max);
    }
}
