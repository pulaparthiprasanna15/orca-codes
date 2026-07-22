import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        if (s == null) return;
        
        System.out.println(reverse(s));
    }

    // Recursive helper function
    private static String reverse(String s) {
        // Base case: if the string is empty or has only one character
        if (s.isEmpty()) {
            return s;
        }
        
        // Recursive step: take the first character and append it to the end of the reversed remaining substring
        return reverse(s.substring(1)) + s.charAt(0);
    }
}