
import java.util.Scanner;

public class DoD_ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String rev = "";

        int n = sc.nextInt();

        for(int i = 0; i < n; i++){
            String word = sc.next().toLowerCase();
            for(int j = word.length() - 1; j >= 0; j--){
                char ch = word.charAt(j);
                if(j == word.length() - 1){
                    rev += Character.toUpperCase(ch);
                } else {
                    rev += ch;
                }
            }
            rev += " ";
        }
        System.out.println(rev);
    }
}
