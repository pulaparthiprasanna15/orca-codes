import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int a = sc.nextInt();
        if (!sc.hasNextInt()) return;
        int b = sc.nextInt();
        if (!sc.hasNextInt()) return;
        int c = sc.nextInt();
        int result = (a + b) * c - (a % c);
        System.out.println(result);
    }
}