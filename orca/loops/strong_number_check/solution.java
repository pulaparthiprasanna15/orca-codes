import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        
        int n = scanner.nextInt();
        int originalNumber = n;
        
        // Precomputed factorials for digits 0 to 9
        int[] factorials = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880};
        
        int sumOfFactorials = 0;
        int temp = n;
        
        // Extract each digit and calculate the sum of factorials
        while (temp > 0) {
            int digit = temp % 10;
            sumOfFactorials += factorials[digit];
            temp /= 10;
        }
        
        // Check if the sum equals the original number
        if (sumOfFactorials == originalNumber) {
            System.out.println("Strong");
        } else {
            System.out.println("Not Strong");
        }
        
        scanner.close();
    }
}