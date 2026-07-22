import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt(); 
            if (isArmstrong(n)) {
                System.out.println("Armstrong");
            } else {
                System.out.println("Not Armstrong");
            }
        }
        scanner.close();
    }
    public static boolean isArmstrong(int n) {
        int originalNum = n;
        int d = 0;        
        int temp = n;
        while (temp > 0) {
            d++;
            temp /= 10;
        }        
        int sum = 0;
        temp = n;
        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, d);
            temp /= 10;
        }
        return sum == originalNum;
    }
}