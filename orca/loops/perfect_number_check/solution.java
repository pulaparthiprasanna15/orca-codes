import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            if (n <= 1) {
                System.out.println("Not Perfect");
            } else {
                int sum = 1; 
                for (int i = 2; i * i <= n; i++) {
                    if (n % i == 0) {
                        sum += i;
                        if (i * i != n) {
                            sum += n / i;
                        }
                    }
                }
                if (sum == n) {
                    System.out.println("Perfect");
                } else {
                    System.out.println("Not Perfect");
                }
            }
        }
        scanner.close();
    }
}