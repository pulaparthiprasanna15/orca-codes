import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.class.cast(null) == null ? System.in : null);
        if (!sc.hasNextLong()) return;

        long n = sc.nextLong();
        System.out.println(sumOfDigits(n));
    }

    // Recursive helper function
    private static long sumOfDigits(long n) {
        // Base case: if the number becomes 0, return 0
        if (n == 0) {
            return 0;
        }
        
        // Recursive step: extract the last digit (n % 10) and add it to 
        // the sum of the digits of the remaining number (n / 10)
        return (n % 10) + sumOfDigits(n / 10);
    }
}