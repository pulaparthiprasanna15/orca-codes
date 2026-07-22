import java.util.Scanner;
public class Main {
    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextFloat()) 
        {
            float cp = sc.nextFloat();
            float sp = sc.nextFloat();
            if (sp > cp)
            {
                float profitPercent = ((sp - cp) / cp) * 100;
                System.out.printf("Profit of %.2f%%\n", profitPercent);
            }
            else if (sp < cp)
            {
                float lossPercent = ((cp - sp) / cp) * 100;
                System.out.printf("Loss of %.2f%%\n", lossPercent);
            } 
            else {
                System.out.println("No Profit No Loss");
            }
        }
        sc.close();
    }
}