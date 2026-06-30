import java.util.Scanner;
public class MatrixMultiplication {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int r1=s.nextInt(),c1=s.nextInt(),c2=s.nextInt();
        int[][] a=new int[r1][c1],b=new int[c1][c2],p=new int[r1][c2];
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                a[i][j] = s.nextInt();
            }
        }
        for (int i = 0; i < c1; i++) {
            for (int j = 0; j < c2; j++) {
                b[i][j] = s.nextInt();
            }
        }
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                for (int k = 0; k < c1; k++) {
                    p[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        for (int[] row : p) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
