import java.util.Scanner;
public class StudentSubjectMarks {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int students=s.nextInt();
        double[][] marks=new double[students][3];
        for(int i=0; i<students; i++) {
            double total=0;
            for(int j=0; j<3; j++) {
                marks[i][j]=s.nextDouble();
                total+=marks[i][j];
            }
            System.out.println("Student "+(i+1)+" total: "+total+", average: "+total/3);
        }
    }
}
