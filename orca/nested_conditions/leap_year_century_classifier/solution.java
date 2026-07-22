import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        
        int year = sc.nextInt();

        if (year % 100 == 0) {
            if (year % 400 == 0) {
                System.out.println("Century Leap Year");
            } else {
                System.out.println("Century Normal Year");
            }
        } else {
            if (year % 4 == 0) {
                System.out.println("Non-Century Leap Year");
            } else {
                System.out.println("Non-Century Normal Year");
            }
        }
    }
}