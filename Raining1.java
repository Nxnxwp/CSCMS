
import java.util.Scanner;

public class Raining1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bucket = sc.nextInt();
        int day = sc.nextInt();
        int[] a = new int[bucket];

        for (int i = 0; i < day; i++) {
            int first = sc.nextInt();
            int last = sc.nextInt();
            for (int j = first - 1; j <= last - 1; j++) {
                a[j] += 1;
            }
        }
        for (int i = 0; i < bucket; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
