import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int andResult = (a == 1 && b == 1) ? 1 : 0;
        int orResult = (a == 1 || b == 1) ? 1 : 0;
        int notAResult = (a == 0) ? 1 : 0;
        System.out.println(andResult);
        System.out.println(orResult);
        System.out.println(notAResult);
        sc.close();
    }
}