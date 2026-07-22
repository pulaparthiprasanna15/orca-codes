import java.util.Scanner;
import java.util.HashMap;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) return;
        String line = sc.nextLine();
        String[] callLogs = line.split("\\s+");
        HashMap<String, Integer> frequencyMap = new HashMap<>();
        String mostFrequentNumber = "";
        int maxFrequency = 0;
        for (String number : callLogs) {
            int currentCount = frequencyMap.getOrDefault(number, 0) + 1;
            frequencyMap.put(number, currentCount);
            if (currentCount > maxFrequency) {
                maxFrequency = currentCount;
                mostFrequentNumber = number;
            }
        }
        System.out.println(mostFrequentNumber);
        
        sc.close();
    }
}