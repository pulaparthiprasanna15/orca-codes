import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextLine()) {
            String s = sc.nextLine().trim();
            StringBuilder stack = new StringBuilder();
            for (int i = 0; i < s.length(); i++) {
                char current = s.charAt(i);
                int len = stack.length();
                if (len > 0 && stack.charAt(len - 1) == current) {
                    stack.deleteCharAt(len - 1);
                } else {
                    stack.append(current);
                }
            }
            System.out.println(stack.toString());
        }   
        sc.close();
    }
}