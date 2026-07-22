import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int larger = Math.max(a, b);
            int smaller = Math.min(a, b);
            int lcm = larger;
                        while (lcm % smaller != 0) {
                lcm += larger;
            }   
            System.out.println(lcm);
        }
        scanner.close();
    }
}