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
        if ((a + b > c) && (a + c > b) && (b + c > a)) {
            System.out.println("Valid");
        } else {
            System.out.println("Invalid");
        }
    }
}