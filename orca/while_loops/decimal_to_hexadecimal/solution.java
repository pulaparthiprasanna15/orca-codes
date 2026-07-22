import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("0");
            return;
        }

        String digits = "0123456789ABCDEF";
        String hex = "";

        while (n > 0) {
            int rem = n % 16;
            hex = digits.charAt(rem) + hex;
            n = n / 16;
        }

        System.out.println(hex);
    }
}