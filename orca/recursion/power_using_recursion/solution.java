import java.util.Scanner;
public class Solution {
    public static long power(int base, int exp) {
        if (exp == 0) {
            return 1;
        }
        return base * power(base, exp - 1);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int b = scanner.nextInt();
            int e = scanner.nextInt();
            System.out.println(power(b, e));
        }
        scanner.close();
    }
}