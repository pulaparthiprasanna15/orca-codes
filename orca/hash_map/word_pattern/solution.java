import java.util.Scanner;
import java.util.HashMap;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);    
        if (!sc.hasNextLine()) return;
        String pattern = sc.nextLine().trim();   
        if (!sc.hasNextLine()) return;
        String s = sc.nextLine().trim();
        String[] words = s.split("\\s+");
        if (pattern.length() != words.length) {
            System.out.println("false");
            return;
        }
        HashMap<Character, String> charToWord = new HashMap<>();
        HashMap<String, Character> wordToChar = new HashMap<>();
        boolean followsPattern = true;
        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String word = words[i];
            if (charToWord.containsKey(c)) {
                if (!charToWord.get(c).equals(word)) {
                    followsPattern = false;
                    break;
                }
            } else {
                charToWord.put(c, word);
            }
            
            // Check word mapping to ensure bijectivity (1-to-1 mapping)
            if (wordToChar.containsKey(word)) {
                if (wordToChar.get(word) != c) {
                    followsPattern = false;
                    break;
                }
            } else {
                wordToChar.put(word, c);
            }
        }
        System.out.println(followsPattern ? "true" : "false"); 
        sc.close();
    }
}