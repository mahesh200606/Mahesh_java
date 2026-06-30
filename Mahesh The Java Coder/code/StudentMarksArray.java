import java.util.Scanner;
public class StudentMarksArray {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        double[] a=new double[5];
        double sum=0,max=Double.NEGATIVE_INFINITY;
        for(int i=0; i<5; i++) {
            a[i]=s.nextDouble();
            sum+=a[i];
            max=Math.max(max,a[i]);
        }
        double avg=sum/5;
        int above=0;
        for (double mark : a) {
            if (mark > avg) {
                above++;
            }
        }
        System.out.println("Average: "+avg+"\nHighest: "+max+"\nAbove average: "+above);
    }
}
