import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLine()) {
            String sentence = scanner.nextLine().trim();
            if (sentence.isEmpty()) {
                System.out.println(0);
            } else {
                String[] words = sentence.split(" ");
                System.out.println(words.length);
            }
        } else {
            System.out.println(0);
        }
        scanner.close();
    }
}