import java.util.Scanner;
public class Main {
    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        if (n <= 0) return;
        int min = sc.nextInt();
        for (int i = 1; i < n; i++)
         {
            int current = sc.nextInt();
            if (current < min)
            {
                min = current;
            }
        }
        System.out.print(min);
    }
}