import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int d = sc.nextInt();
        if (d >= 1 && d <= 5) {
            System.out.println("Weekday");
        } else if (d == 6 || d == 7) {
            System.out.println("Weekend");
        } else {
            System.out.println("Invalid Day");
        }
    }
}