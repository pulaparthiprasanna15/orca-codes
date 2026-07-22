import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String firstName = sc.next();
        String lastName = sc.next();
        System.out.println("Hello " + firstName + " " + lastName + "!");
        sc.close();
    }
}