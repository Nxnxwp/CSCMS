
import java.util.Scanner;

public class DoD_Average {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int R = sc.nextInt();
        int C = sc.nextInt();

        double[][] a = new double[R][C];

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                a[i][j] = sc.nextDouble();
            }
        }

        System.out.println("Average of each row:");
        for (int i = 0; i < R; i++) {
            double rowSum = 0;
            for (int j = 0; j < C; j++) {
                rowSum += a[i][j];
            }
            System.out.printf("%.2f ", rowSum / C);
        }
        System.out.println();

        System.out.println("Average of each column:");
        for (int j = 0; j < C; j++) {
            double colSum = 0;
            for (int i = 0; i < R; i++) {
                colSum += a[i][j];
            }
            System.out.printf("%.2f ", colSum / R);
        }
        System.out.println();

        sc.close();
    }
}
