import java.io.File;
import java.util.*;
import edu.duke.*;

public class VigenereBreaker {
    private int keyL = 0;
    private int countWords = 0;
    private int bestResultForAllLangs = 0;
    private String nameOfTheLang = null;
    private String savedDecrypted = null;
    private int[] keyResult = null;

    public String sliceString(String message, int whichSlice, int totalSlices) {
        StringBuilder sb = new StringBuilder();
        for (int k = whichSlice; k < message.length(); k += totalSlices ) {
            if (Character.isLetter(message.charAt(k))) {
                sb.append(message.charAt(k));
            }
        }
        return sb.toString();
    }

    public int[] tryKeyLength(String encrypted, int klength, char mostCommon) {
        int[] key = new int[klength];
        CaesarCracker cc = new CaesarCracker(mostCommon);
        for (int k = 0; k < klength; k ++ ) {
            String slicedString = sliceString(encrypted, k, klength);
            key[k] = cc.getKey(slicedString);
        }
        return key;
    }

    public HashSet<String> readDictionary(FileResource fr) {
        HashSet<String> set = new HashSet<String>();
        for(String lines: fr.lines()) {
            lines = lines.toLowerCase();
            set.add(lines);
        }
        return set;
    }

    public int countWords(String message, HashSet<String> dictionary) {
        int count = 0;
        String[] words = message.split("\\W+");
        for (String word : words) {
            word = word.toLowerCase();
            if (dictionary.contains(word)) {
                count ++;
            }
        }
        return count;
    }

    public String breakForLanguage(String encrypted, HashSet<String> dictionary) {
        int count;
        int max = 0;
        String decrypted = null;
        String result = null;

        // --------------------------------------------------
        for (int keyLength = 1; keyLength <= 100; keyLength++) {
            count = 0;
            char mostCommon = mostCommonCharIn(dictionary);
            int[] key = tryKeyLength(encrypted, keyLength, mostCommon);
            VigenereCipher vc = new VigenereCipher(key);
            decrypted = vc.decrypt(encrypted);
            count += countWords(decrypted, dictionary);
            if (max < count) {
                max = count;
                result = decrypted;
                keyResult = key;
            }  
        }

        // Save the found key length
        keyL = keyResult.length;

        // Save the number of  real words in countWords
        countWords = max;
        return result;
    }

    public char mostCommonCharIn(HashSet<String> dictionary) {
        char mostCommon = 'a';
        int mostAppear = 0;
        HashMap<Character, Integer> alphabetMap = new HashMap<Character, Integer>();
        int index = 1;
        for (char c = 'a'; c <= 'z'; c++) {
            alphabetMap.put(c, index++);
        }
        for (String s : dictionary) {
            s = s.toLowerCase();
            for (int k = 0; k < s.length(); k ++) {
                if (alphabetMap.containsKey(s.charAt(k))) {
                    alphabetMap.put(s.charAt(k), alphabetMap.get(s.charAt(k)) + 1);
                }
            }
        }

        for (Character c : alphabetMap.keySet()) {
            if (mostAppear < alphabetMap.get(c)) {
                mostAppear = alphabetMap.get(c);
                mostCommon = c;
            }
        }
        return mostCommon;
    }

    public void breakForAllLangs(String encrypted, HashMap<String, HashSet<String>> languages) {
        for (String name : languages.keySet()) {
            String decrypted = breakForLanguage(encrypted, languages.get(name));
            if (bestResultForAllLangs < countWords) {
                bestResultForAllLangs = countWords;
                nameOfTheLang = name;
                savedDecrypted = decrypted;
            }
        }
        System.out.println("Decrypted :" + savedDecrypted);
        System.out.println("Name of the language: " + nameOfTheLang);
        for (int k = 0 ; k < keyResult.length; k ++) {
            System.out.println(keyResult[k] + ", ");
        }
    }

    public void breakVigenere () {
        FileResource fileR = new FileResource();
        String s = fileR.asString();
        // int klength = 4;
        // char mostCommon = 'e';
        // int[] key = tryKeyLength(s, klength, mostCommon);
        // VigenereCipher vc = new VigenereCipher(key);
        // String decrypt = vc.decrypt(s);
        // System.out.println("Decrypted Message: " + decrypt);


        // --- Unknown key length
        // FileResource dicFR = new FileResource();
        // HashSet<String> set = readDictionary(dicFR);
        // String decrypted = breakForLanguage(s, set);
        // System.out.println("Decrypted Message: " + decrypted);
        // System.out.println("Key length: " + keyL);
        // System.out.println("Counts: " + countWords);
        // int firstNewLine = decrypted.indexOf("\n");
        // String firstLine;

        // if (firstNewLine != -1) {
        //     firstLine = decrypted.substring(0, firstNewLine);
        // } else {
        //     firstLine = decrypted; 
        // }

        // System.out.println(firstLine);
        DirectoryResource dr = new DirectoryResource();
        HashMap<String, HashSet<String>> map = new HashMap<String, HashSet<String>>();

        for (File f : dr.selectedFiles()){
            FileResource fr = new FileResource(f);
            System.out.println("Putting " + f.getName() + " in HashMap.");
            map.put(f.getName(), readDictionary(fr));
        }
        breakForAllLangs(s, map);

    }
    public static void main(String[] args) {
        VigenereBreaker vb = new VigenereBreaker();
        vb.breakVigenere();
        // FileResource fr = new FileResource();
        // int klength = 4;
        // char mostCommon = 'e';
        // int[] key = vb.tryKeyLength(fr.asString(), klength, mostCommon);
        // for (int i = 0; i < klength ; i ++ ) {
        //     System.out.println("key " + i + ": " + key[i]);
        // }
    }
}
