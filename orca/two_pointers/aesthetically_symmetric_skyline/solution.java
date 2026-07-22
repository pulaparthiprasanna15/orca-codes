import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        while (scanner.hasNextInt()) {
            list.add(scanner.nextInt());
        }
        int n = list.size();
        int[] heights = new int[n];
        for (int i = 0; i < n; i++) {
            heights[i] = list.get(i);
        }
        System.out.println(isAestheticallySymmetric(heights));   
        scanner.close();
    }
    public static boolean isAestheticallySymmetric(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        while (left < right) {
            if (Math.abs(heights[left] - heights[right]) > 1) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}