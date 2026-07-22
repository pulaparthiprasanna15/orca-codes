import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        if (!scanner.hasNext()) return;
        String s = scanner.next();
        if (!scanner.hasNext()) return;
        String f = scanner.next();
        
        // Validate subscription tier
        if (!s.equals("free") && !s.equals("pro") && !s.equals("enterprise")) {
            System.out.println("Invalid Tier");
            return;
        }
        
        // Validate feature tier
        if (!f.equals("basic") && !f.equals("advanced") && !f.equals("premium")) {
            System.out.println("Invalid Feature");
            return;
        }
        
        // Check access rules using nested conditions
        if (s.equals("free")) {
            if (f.equals("basic")) {
                System.out.println("Access Granted");
            } else {
                System.out.println("Upgrade Required");
            }
        } else if (s.equals("pro")) {
            if (f.equals("basic") || f.equals("advanced")) {
                System.out.println("Access Granted");
            } else {
                System.out.println("Upgrade Required");
            }
        } else if (s.equals("enterprise")) {
            System.out.println("Access Granted");
        }
        
        scanner.close();
    }
}