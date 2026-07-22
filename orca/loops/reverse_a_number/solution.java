import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextLong()) {
            long n = sc.nextLong();
            long reversed = 0;
            while (n > 0) {
                long digit = n % 10;
                reversed = reversed * 10 + digit;
                n /= 10;
            }            
            System.out.println(reversed);
        }
        sc.close();
    }
}