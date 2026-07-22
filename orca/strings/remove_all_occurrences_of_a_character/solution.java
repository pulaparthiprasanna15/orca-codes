import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextLine()) {
            String S = sc.nextLine();
            String C = sc.hasNext() ? sc.next() : "";
            String result = S.replace(C, "");
            if (result.isEmpty()) {
                System.out.println("EMPTY");
            } else {
                System.out.println(result);
            }
        }
        sc.close();
    }
}