package wordplay;
import edu.duke.*;

public class WordPlay {
    public boolean isVowel(char ch) {
        char input = ch;
        input = Character.toLowerCase(ch);
        if (input == 'a' || input == 'e' || 
            input == 'i' || input == 'u' || input == 'o') {
            return true;
        }
        return false;
    }
    
    public String replaceVowels (String phrase, char ch) {
        StringBuilder sb = new StringBuilder(phrase);
        for (int k = 0; k < sb.length(); k ++) {
            if (isVowel(sb.charAt(k))) {
                sb.setCharAt(k, ch);
            }
        }
        phrase = sb.toString();
        return phrase;
    }

    public String emphasize (String phrase, char ch) {
        StringBuilder sb = new StringBuilder(phrase);
        int numLocation = 1;
        for (int k = 0; k < sb.length(); k ++) {
            if (Character.toLowerCase(sb.charAt(k)) == ch) {
                if (numLocation % 2 == 0) {
                    sb.setCharAt(k, '+');
                }
                else {
                    sb.setCharAt(k, '*');
                }
            }
            numLocation ++;
        }
        phrase = sb.toString();
        return phrase;
    }

    public static void main(String[] args) {
        WordPlay wp = new WordPlay();
        // boolean bool = wp.isVowel('u');
        // if (bool) {
        //     System.out.println("return true");
        // }
        // else {
        //     System.out.println("return false");
        // }
    
        // ----------------------------------------
        // String phrase = wp.replaceVowels("Hello World", '*');
        // System.out.println("Phrase: " + phrase);

        // ----------------------------------------
        String emphasizeString = wp.emphasize("dna ctgaaactga", 'a'); 
        System.out.println("Emphasized String: " + emphasizeString);
        emphasizeString = wp.emphasize("Mary Bella Abracadabra", 'a');
        System.out.println("Emphasized String: " + emphasizeString);
    }
}
