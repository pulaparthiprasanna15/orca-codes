import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.trim().isEmpty()) {
            return;
        }

        String[] parts = line.trim().split("\\s+");
        int n = parts.length;
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }

        if (n == 0) return;

        // Two-pointer approach
        int uniqueIndex = 0; // Points to the last known unique element
        for (int i = 1; i < n; i++) {
            if (nums[i] != nums[uniqueIndex]) {
                uniqueIndex++;
                nums[uniqueIndex] = nums[i];
            }
        }

        // Print the unique elements separated by space
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= uniqueIndex; i++) {
            sb.append(nums[i]);
            if (i < uniqueIndex) {
                sb.append(" ");
            }
        }
        System.out.println(sb.toString());
    }
}