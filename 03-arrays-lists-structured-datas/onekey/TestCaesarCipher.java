package onekey;

import edu.duke.FileResource;

public class TestCaesarCipher {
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

    public void simpleTests() {
        FileResource fr = new FileResource();
        CaesarCipher cc = new CaesarCipher(15);
        String encrypted = cc.encrypt(fr.asString());
        String decrypted = cc.decrypt(encrypted);
        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);

        System.out.println("---- Calling breakCaesarCipher ----");
        breakCaesarCipher(encrypted);
    }

    public void breakCaesarCipher(String input) {
        int[] countLetters = countLetters(input);
        int maxIndex = maxIndex(countLetters);
        int dkey = maxIndex - 4;
        if (maxIndex < 4) {
            dkey = 26 - (4 - maxIndex);
        }
        System.out.println("dkey: " + dkey);
        CaesarCipher cc = new CaesarCipher(dkey);
        String encrypted = cc.encrypt(input);
        String decrypted = cc.decrypt(encrypted);
        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);
    }

    public static void main(String[] args) {
        TestCaesarCipher test = new TestCaesarCipher();
        test.simpleTests();
    }
}
