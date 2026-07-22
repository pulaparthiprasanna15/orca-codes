import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            long reversed = 0; // Use long to prevent integer overflow
            
            while (n != 0) {
                int lastDigit = n % 10;
                reversed = reversed * 10 + lastDigit;
                n /= 10;
            }
            
            System.out.println(reversed);
        }
        
        scanner.close();
    }
}