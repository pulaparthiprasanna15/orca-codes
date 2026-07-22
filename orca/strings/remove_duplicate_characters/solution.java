import java.util.Scanner;
import java.util.LinkedHashSet;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLine()) {
            String s = scanner.nextLine();
            LinkedHashSet<Character> set = new LinkedHashSet<>();
            for (int i = 0; i < s.length(); i++) {
                set.add(s.charAt(i));
            }
            StringBuilder sb = new StringBuilder();
            for (char ch : set) {
                sb.append(ch);
            }   
            System.out.println(sb.toString());
        }
        scanner.close();
    }
}