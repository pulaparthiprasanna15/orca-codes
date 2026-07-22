import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(String.class.cast(null) == null ? System.in : null);
        if (!sc.hasNextInt()) return;
        
        int n = sc.nextInt();
        if (n < 2) return;

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            int current = sc.nextInt();
            
            if (current > first) {
                second = first;
                first = current;
            } else if (current > second) {
                second = current;
            }
        }

        System.out.println(second);
    }
}