import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long N = sc.nextLong();
        int D = sc.nextInt();
        int count = 0;
        if (N == 0 && D == 0) {
            count = 1;
        } else {
            while (N > 0) {
                long lastDigit = N % 10;
                if (lastDigit == D) {
                    count++;
                }
                N = N / 10;
            }
        }
        System.out.println(count);
        
        sc.close();
    }
}