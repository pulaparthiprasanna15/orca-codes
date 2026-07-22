import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int n = sc.nextInt();
        sc.nextLine(); 
        int totalChars = 0;
        for (int i = 0; i < n; i++) {
            if (sc.hasNextLine()) {
                totalChars += sc.nextLine().length();
            }
        }  
        System.out.println(totalChars);
    }
}