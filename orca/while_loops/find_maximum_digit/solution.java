import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            int maxDigit = 0;
                        while (n > 0) {
                int currentDigit = n % 10;
                if (currentDigit > maxDigit) {
                    maxDigit = currentDigit;
                }
                n /= 10;
            }   
            System.out.println(maxDigit);
        }
        scanner.close();
    }
}