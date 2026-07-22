import java.util.Scanner;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextDouble()) return;
        double w = sc.nextDouble();
        int z = sc.nextInt();
        if (z == 1) {
            if (w <= 5) {
                System.out.println(50);
            } else if (w <= 20) {
                System.out.println(100);
            } else {
                System.out.println(200);
            }
        } else if (z == 2) {
            if (w <= 5) {
                System.out.println(100);
            } else if (w <= 20) {
                System.out.println(250);
            } else {
                System.out.println(500);
            }
        } else if (z == 3) {
            if (w <= 5) {
                System.out.println(500);
            } else if (w <= 20) {
                System.out.println(1500);
            } else {
                System.out.println(3000);
            }
        } else {
            System.out.println("Invalid Zone");
        }
    }
}