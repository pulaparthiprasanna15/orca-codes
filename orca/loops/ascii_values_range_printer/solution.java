import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNext()) return;
        char c1 = scanner.next().charAt(0);
        if (!scanner.hasNext()) return;
        char c2 = scanner.next().charAt(0);        
        for (char c = c1; c <= c2; c++) {
            System.out.println(c + ": " + (int) c);
        }
        scanner.close();
    }
}