import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            if (n >= 1 && n <= 100) {
                if (n % 2 == 0 && n % 3 == 0) {
                    System.out.println("Divisible by 6");
                } else if (n % 2 == 0) {
                    System.out.println("Divisible by 2");
                } else if (n % 3 == 0) {
                    System.out.println("Divisible by 3");
                } else {
                    System.out.println("Not divisible by 2 or 3");
                }
            } else {
                System.out.println("Out of Range");
            }
        }  
        sc.close();
    }
}