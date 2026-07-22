import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            int b = scanner.nextInt();
                        if (n == 1) {
                System.out.println("Yes");
            } else {
                while (n > 1 && n % b == 0) {
                    n /= b;
                }
                                if (n == 1) {
                    System.out.println("Yes");
                } else {
                    System.out.println("No");
                }
            }
        }
        scanner.close();
    }
}