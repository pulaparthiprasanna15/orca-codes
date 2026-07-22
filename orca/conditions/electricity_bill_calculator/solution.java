import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextDouble()) {
            double u = sc.nextDouble();
            double bill = 0.0;
            
            if (u <= 100) {
                bill = u * 1.50;
            } else if (u <= 200) {
                bill = (100 * 1.50) + ((u - 100) * 2.50);
            } else if (u <= 300) {
                bill = (100 * 1.50) + (100 * 2.50) + ((u - 200) * 4.00);
            } else {
                bill = (100 * 1.50) + (100 * 2.50) + (100 * 4.00) + ((u - 300) * 6.00);
            }
            
            System.out.printf("%.2f\n", bill);
        }
        sc.close();
    }
}