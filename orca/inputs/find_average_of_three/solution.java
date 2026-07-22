import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        int Y = sc.nextInt();
        int Z = sc.nextInt();
        double average = (double) (X + Y + Z) / 3.0;
        System.out.printf("%.2f\n", average);
        sc.close();
    }
}