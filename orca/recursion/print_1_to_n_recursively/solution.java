import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            print1ToN(n);
        }
    }

    public static void print1ToN(int n) {
        if (n <= 0) {
            return;
        }
        print1ToN(n - 1);
        System.out.print(n + (n > 1 || n == 1 ? " " : ""));
    }
}