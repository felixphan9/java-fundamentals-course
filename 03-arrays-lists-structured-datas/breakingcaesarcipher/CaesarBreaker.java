package breakingcaesarcipher;

import java.util.Random;
import edu.duke.FileResource;
import wordplay.CaesarCipher;

public class CaesarBreaker {
    public void eyeballDecrypt(String encrypted) {
        CaesarCipher cc = new CaesarCipher();
        for (int k = 0; k < 26; k++) {
            String s = cc.encrypt(encrypted, k);
            System.out.println(k + "\t" + s);
        }
    }
    
    public String decrypt(String encrypted){
        CaesarCipher cc = new CaesarCipher();
        int[] freqs = countLetters(encrypted);
        int maxDex = maxIndex(freqs);
        int dkey = maxDex - 4;
        if (maxDex < 4) {
            dkey = 26 - (4 - maxDex);
        }
        System.out.println("Key: " + dkey);
        String message = cc.encrypt(encrypted, 26-dkey);
        return message;
    }

    public void testDecrypt() {
        String text = decrypt("Pi cddc qt xc iwt rdcutgtcrt gddb lxiw ndjg wpi dc udg p hjgegxht epgin. NTAA ADJS!");
        System.out.println("Text: " + text);
    }

    public String halfOfString (String message, int start) {
        StringBuilder newMessage = new StringBuilder();
        boolean flagEven = true;
        if (start % 2 == 0) {
            flagEven = true;
        }
        else {
            flagEven = false;
        }
        for (int k = start; k < message.length(); k++) {
            if ( flagEven && (k % 2 == 0)) {
                newMessage.append(message.charAt(k));
            }
            if ( !flagEven && (k % 2 != 0)) {
                newMessage.append(message.charAt(k));
            }
        }
        return newMessage.toString();
    }

    public int getKey(String s){
        int[] countLetters = countLetters(s);
        int maxIndex = maxIndex(countLetters);
        int dkey = maxIndex - 4;
        if (maxIndex < 4) {
            dkey = 26 - (4 - maxIndex);
        }
        return dkey;
    }

    public String decryptTwoKeys(String encrypted) {
        String firstString = halfOfString(encrypted, 0);
        String secondString = halfOfString(encrypted, 1);
        int keyOne = getKey(firstString);
        int keyTwo = getKey(secondString);


        System.out.println("Key One: " + keyOne);
        System.out.println("Key Two: " + keyTwo);
                
        CaesarCipher cc = new CaesarCipher();
        String message = cc.encryptTwoKeys(encrypted, 26 - keyOne, 26 - keyTwo);
        return message;
    }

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

    public void simulate(int rolls) {
        Random rand = new Random();
        int[] counts = new int[13];

        for(int k=0; k < rolls; k++){
            int d1 = rand.nextInt(6) + 1;
            int d2 = rand.nextInt(6) + 1;
            counts[d1+d2] += 1;
        }
        for (int k = 2; k <= 12; k ++ ) {
            System.out.println(k + "'s =\t" + counts[k] + "\t" + 100.0 * counts[k]/rolls);
        }
    }

    public void simpleSimulate(int rolls) {
        Random rand = new Random();
        int twos = 0;
        int twelves = 0;

        for(int k=0; k < rolls; k++){
            int d1 = rand.nextInt(6) + 1;
            int d2 = rand.nextInt(6) + 1;
            if (d1 + d2 == 2){
                twos += 1;
            }
            else if (d1 + d2 == 12){
                twelves += 1;
            }
        }

        System.out.println("2's=\t" + twos + "\t" + 100.0 * twos/rolls);
        System.out.println("12's=\t" + twelves + "\t" + 100.0 * twelves/rolls);
    }
    
    public String[] getCommon() {
        FileResource resource = new FileResource("data/common.txt");
        String[] common = new String[20];
        int index = 0;
        for(String s : resource.words()){
            common[index] = s;
            index += 1;
        }
         return common;
    }

    public int indexOf(String[] list, String word) {
        for (int k = 0; k < list.length; k++) {
            if (list[k].equals(word)) {
                return k;
            }
        }
        return -1;
    }

    public void countWords(FileResource resource, String[] common, int[] counts){
        for(String word : resource.words()){
            word = word.toLowerCase();
            int index = indexOf(common,word);
            if (index != -1) {
                counts[index] += 1;
            }
        }
    }

    public void countShakespeare() {
        String[] plays = {"caesar.txt", "errors.txt", "hamlet.txt",
                          "likeit.txt", "macbeth.txt", "romeo.txt"};
        
        String[] common = getCommon();
        int[] counts = new int[common.length];
        
        for (int k = 0; k < plays.length; k++) {
            FileResource resource = new FileResource("data/" + plays[k]);
            countWords(resource, common, counts);
            System.out.println("done with " + plays[k]);
        }
        
        for (int k = 0; k < common.length; k++) {
            System.out.println(common[k] + "\t" + counts[k]);
        }
    }
    
    public static void main(String[] args) {
        CaesarBreaker cb = new CaesarBreaker();
        CaesarCipher cc = new CaesarCipher();

        // FileResource fr = new FileResource();
        // String message = fr.asString();
        // System.out.println("Original Message: " + message);
        // String encrypted = cc.encryptTwoKeys(message, 23, 2);

        // System.out.println("Encrypted Message: " + encrypted);
        // String encrypted = "Top ncmy qkff vi vguv vbg ycpx";
        // String decrypted = cc.encryptTwoKeys(encrypted, 26 - 2, 26 - 20);
        // System.out.println("Decrypted: " + decrypted);

        FileResource fr = new FileResource();
        String encrypted = fr.asString();
        String decrypted = cb.decryptTwoKeys(encrypted);
        System.out.println("Decrypted: " + decrypted);
    }
}
