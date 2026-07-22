import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        while (N % 10 == 0 && N > 0) {
            N = N / 10;
        }
        System.out.println(N);
        sc.close();
    }
}