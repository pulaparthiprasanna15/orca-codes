import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int age = scanner.nextInt();
            int day = scanner.nextInt();
            boolean isWeekend = (day == 6 || day == 7);
            int price = 0;
            if (age < 12) {
                price = isWeekend ? 150 : 100;
            } else if (age >= 12 && age <= 59) {
                price = isWeekend ? 300 : 200;
            } else {
                price = isWeekend ? 200 : 150;
            }
            System.out.println(price);
        }
        
        scanner.close();
    }
}