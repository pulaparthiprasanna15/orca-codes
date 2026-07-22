import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int age = scanner.nextInt();
            if (age < 0 || age > 150) {
                System.out.println("Invalid");
            } else if (age >= 0 && age <= 2) {
                System.out.println("Infant");
            } else if (age >= 3 && age <= 12) {
                if (age <= 7) {
                    System.out.println("Child (Junior)");
                } else {
                    System.out.println("Child (Senior)");
                }
            } else if (age >= 13 && age <= 17) {
                System.out.println("Teenager");
            } else if (age >= 18 && age <= 59) {
                if (age <= 35) {
                    System.out.println("Adult (Young)");
                } else {
                    System.out.println("Adult (Middle)");
                }
            } else if (age >= 60) {
                System.out.println("Senior Citizen");
            }
        }
        scanner.close();
    }
}