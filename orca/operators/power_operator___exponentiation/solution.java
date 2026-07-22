import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int base = sc.nextInt();
        if (!sc.hasNextInt()) return;
        int exponent = sc.nextInt();
        int result = (int) Math.pow(base, exponent);
        System.out.println(result);
    }
}