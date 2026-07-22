import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] a = sc.nextLine().split(" ");
        int target = sc.nextInt();
        int l = 0;
        int r = a.length - 1;
        while (l <= r) 
        {
            int m = (l + r) / 2;
            int num = Integer.parseInt(a[m]);
            if (num == target) 
            {
                System.out.println(m);
                return;
            } 
            else if (num < target) 
            {
                l = m + 1;
            } 
            else 
            {
                r = m - 1;
            }
        }
        System.out.println(l);
    }
}