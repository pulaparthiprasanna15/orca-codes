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
        int[] height = new int[n];
        for (int i = 0; i < n; i++) {
            height[i] = Integer.parseInt(parts[i]);
        }

        // Two-pointer approach
        int left = 0;
        int right = n - 1;
        int maxWater = 0;

        while (left < right) {
            // Width between the two lines
            int width = right - left;
            
            // The water height is limited by the shorter line
            int currentHeight = Math.min(height[left], height[right]);
            
            // Update max water if the current container holds more
            int currentWater = width * currentHeight;
            if (currentWater > maxWater) {
                maxWater = currentWater;
            }

            // Move the pointer pointing to the shorter line
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println(maxWater);
    }
}