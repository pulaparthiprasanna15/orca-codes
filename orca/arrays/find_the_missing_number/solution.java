import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int numElements = sc.nextInt(); 
            long n = numElements + 1; 
            long expectedSum = (n * (n + 1)) / 2;
            long actualSum = 0;
            for (int i = 0; i < numElements; i++) {
                if (sc.hasNextInt()) {
                    actualSum += sc.nextInt();
                }
            }
            System.out.println(expectedSum - actualSum);
        }
        sc.close();
    }
}