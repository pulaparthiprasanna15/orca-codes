import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        if (n <= 0) return;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int last = arr[n - 1];
        System.out.print(last + " ");
        for (int i = 0; i < n - 1; i++) {
            System.out.print(arr[i]);
            if (i < n - 2) {
                System.out.print(" ");
            }
        }
    }
}