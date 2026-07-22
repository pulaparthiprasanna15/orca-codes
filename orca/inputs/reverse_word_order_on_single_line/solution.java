import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNext()) {
            String word1 = sc.next();
            String word2 = sc.next();
            String word3 = sc.next();
            System.out.println(word3 + " " + word2 + " " + word1);
        }
        sc.close();
    }
}