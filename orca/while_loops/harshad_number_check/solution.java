import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        
        int originalN = N;
        int sumOfDigits = 0;
        while (N > 0) {
            sumOfDigits += N % 10;
            N = N / 10;
        }
        
        // Check if the original number is divisible by the sum of its digits
        if (originalN % sumOfDigits == 0) {
            System.out.println("Harshad");
        } else {
            System.out.println("Not Harshad");
        }
        
        sc.close();
    }
} 