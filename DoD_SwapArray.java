
import java.util.Arrays;
import java.util.Scanner;

public class DoD_SwapArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double[] a = new double[n];

        for(int i = 0; i < n; i++){
            a[i] = sc.nextDouble();
        }

        Arrays.sort(a);

        for(int i = 0; i < n / 2; i++){
            if(i % 2 == 0){
                double temp = a[i];
                a[i] = a[n - 1 - i];
                a[n - 1 - i] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.printf("%.2f",a[i]);
            System.out.printf(" ");
        }
    }
}