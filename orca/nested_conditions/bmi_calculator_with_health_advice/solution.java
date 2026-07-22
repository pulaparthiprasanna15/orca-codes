import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextDouble()) {
            double weight = scanner.nextDouble();
            double height = scanner.nextDouble();
            double bmi = weight / (height * height);
            System.out.printf("%.1f\n", bmi);
            if (bmi < 18.5) {
                System.out.println("Underweight");
            } else if (bmi < 25.0) {
                System.out.println("Normal");
            } else if (bmi < 30.0) {
                System.out.println("Overweight");
            } else {
                System.out.println("Obese");
            }
        }
        scanner.close();
    }
}