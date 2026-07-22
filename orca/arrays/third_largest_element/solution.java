import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.class.cast(null) == null ? System.in : null);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        
        // Using a value smaller than the lowest possible element constraint (-10^6)
        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            long current = sc.nextLong();

            // Only process distinct elements to find the third largest *distinct* element
            if (current == first || current == second || current == third) {
                continue;
            }

            if (current > first) {
                third = second;
                second = first;
                first = current;
            } else if (current > second) {
                third = second;
                second = current;
            } else if (current > third) {
                third = current;
            }
        }
        if (third == Long.MIN_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(third);
        }
    }
}