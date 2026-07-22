import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int max = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                int current = sc.nextInt();
                if (current > max) {
                    max = current;
                }
            }   
            System.out.println(max);
        }
        sc.close();
    }
}