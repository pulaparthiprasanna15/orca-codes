import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNext()) {
            String p1 = sc.next();
            String p2 = sc.next();

            if (p1.equalsIgnoreCase(p2)) {
                System.out.println("Draw");
            } else if ((p1.equalsIgnoreCase("rock") && p2.equalsIgnoreCase("scissors")) ||
                       (p1.equalsIgnoreCase("scissors") && p2.equalsIgnoreCase("paper")) ||
                       (p1.equalsIgnoreCase("paper") && p2.equalsIgnoreCase("rock"))) {
                System.out.println("Player 1 Wins");
            } else {
                System.out.println("Player 2 Wins");
            }
        }
    }
}