
import java.util.Scanner;

public class CutString1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine().toLowerCase();
        if (text.isEmpty()) {
            System.out.println(0);
            return;
        }

        int count = 1;
        boolean[] seen = new boolean[26];

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            int index = c - 'a';

            if (seen[index]) {
                count++;
                seen = new boolean[26];
            }
            seen[index] = true;
        }

        System.out.println(count);
    }
}
