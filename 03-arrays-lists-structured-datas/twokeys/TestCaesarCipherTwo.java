package twokeys;
import edu.duke.FileResource;

public class TestCaesarCipherTwo  {
    public int[] countLetters(String message) {
        String alph = "abcdefghijklmnopqrstuvwxyz";
        int[] counts = new int[26];
        for (int k = 0; k < message.length(); k++) {
            char ch = Character.toLowerCase(message.charAt(k));
            int dex = alph.indexOf(ch);
            if (dex != -1) {
                counts[dex] += 1;
            }
        }
        return counts;
    }

    public int maxIndex(int[] vals) {
        int maxDex = 0;
        for (int k = 0; k < vals.length; k++) {
            if (vals[k] > vals[maxDex]) {
                maxDex = k;
            }
        }
        return maxDex;
    }

    private String halfOfString (String message, int start) {
        String answer = "";   	
        for (int k = start; k < message.length() ; k+= 2) {
            answer = answer + message.charAt(k);    	
        }
        return answer;
    }

    public void simpleTests() {
        FileResource fr = new FileResource();

        CaesarCipherTwo ccTwo = new CaesarCipherTwo(14, 24);
        String encrypted = ccTwo.encrypt(fr.asString());
        String decrypted = ccTwo.decrypt(encrypted);
        System.out.println("Encrypted Two keys (x, x): " + encrypted);
        System.out.println("Decrypted Two keys (x, x): " + decrypted);

        // --- no pre-known keys ---
        breakCaesarCipher(fr.asString());
    }

    public void breakCaesarCipher(String input) {
        String firstString = halfOfString(input, 0);
        String secondString = halfOfString(input, 1);
        int dkey1 = 0;
        int dkey2 = 0;
        // --- First String & Second String Keys ---
        for (int i = 0; i <= 1; i++ ) {
            int[] countLetters;
            if (i == 0 ) {
                countLetters = countLetters(firstString);
                int maxIndex = maxIndex(countLetters);
                dkey1 = maxIndex - 4;
                if (maxIndex < 4) {
                    dkey1 = 26 - (4 - maxIndex);
                }
            }
            else {
                countLetters = countLetters(secondString);
                int maxIndex = maxIndex(countLetters);
                dkey2 = maxIndex - 4;
                if (maxIndex < 4) {
                    dkey2 = 26 - (4 - maxIndex);
                }
            }

        }
        System.out.println("dkey1: " + dkey1);
        System.out.println("dkey2: " + dkey2);
        CaesarCipherTwo ccTwo = new CaesarCipherTwo(dkey1, dkey2);
        String decrypted = ccTwo.decrypt(input);
        // System.out.println("Encrypted (no pre-known keys): " + encrypted);
        System.out.println("Decrypted (no pre-known keys): " + decrypted);
    }

    public static void main(String[] args) {
        TestCaesarCipherTwo testTwo = new TestCaesarCipherTwo();
        testTwo.simpleTests();
    }
}
