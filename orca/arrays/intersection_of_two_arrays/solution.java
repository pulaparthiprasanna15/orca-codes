import java.util.Scanner;
import java.util.TreeSet;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int N = sc.nextInt();
        HashSet<Integer> setA = new HashSet<>();
        for (int i = 0; i < N; i++) {
            setA.add(sc.nextInt());
        }
        if (!sc.hasNextInt()) return;
        int M = sc.nextInt();
        TreeSet<Integer> intersection = new TreeSet<>();
        for (int i = 0; i < M; i++) {
            int element = sc.nextInt();
            if (setA.contains(element)) {
                intersection.add(element);
            }
        }
        if (intersection.isEmpty()) {
            System.out.println("None");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int num : intersection) {
                sb.append(num).append(" ");
            }
            System.out.println(sb.toString().trim());
        }
        
        sc.close();
    }
}