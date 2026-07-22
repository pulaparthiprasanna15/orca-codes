import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int B = sc.nextInt();
        int E = sc.nextInt();
        long result = 1;
        for (int i = 0; i < E; i++) {
            result *= B;
        }
        System.out.println(result);
        
        sc.close();
    }
}