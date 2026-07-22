import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2);
        int distanceValue = 0;

        for (int val : arr1) {
            if (isValid(arr2, val, d)) {
                distanceValue++;
            }
        }

        return distanceValue;
    }

    private static boolean isValid(int[] arr2, int val, int d) {
        int left = 0;
        int right = arr2.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (Math.abs(arr2[mid] - val) <= d) {
                return false;
            }

            if (arr2[mid] < val) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read line 1: arr1 elements
        if (!sc.hasNextLine()) return;
        String[] line1 = sc.nextLine().trim().split("\\s+");
        int[] arr1 = new int[line1.length];
        for (int i = 0; i < line1.length; i++) {
            arr1[i] = Integer.parseInt(line1[i]);
        }

        // Read line 2: arr2 elements
        if (!sc.hasNextLine()) return;
        String[] line2 = sc.nextLine().trim().split("\\s+");
        int[] arr2 = new int[line2.length];
        for (int i = 0; i < line2.length; i++) {
            arr2[i] = Integer.parseInt(line2[i]);
        }

        // Read line 3: d
        int d = sc.nextInt();

        // Print final result
        System.out.println(findTheDistanceValue(arr1, arr2, d));

        sc.close();
    }
}