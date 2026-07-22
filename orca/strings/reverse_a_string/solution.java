import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) return;
        String s = sc.nextLine();
        
        StringBuilder sb = new StringBuilder(s);
        System.out.println(sb.reverse().toString());
    }
}