import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            
            for (int i = 0; i < n; i++) {
                if (sc.hasNextInt()) {
                    arr[i] = sc.nextInt();
                }
            }
            
            // Print in reverse order
            for (int i = n - 1; i >= 0; i--) {
                System.out.print(arr[i]);
                if (i > 0) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
} 