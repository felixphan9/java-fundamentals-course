package wordplay;

import edu.duke.FileResource;

public class CaesarCipher {
    public String encrypt (String input, int key) {
        StringBuilder encrypted = new StringBuilder(input);
        String alphabetUpperCase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String alphabetLowerCase = "abcdefghijklmnopqrstuvwxyz";
        // Compute the shifted alphabet
        String shiftedAlphabetUpperCase = alphabetUpperCase.substring(key) + alphabetUpperCase.substring(0,key);
        String shiftedAlphabetLowerCase = alphabetLowerCase.substring(key) + alphabetLowerCase.substring(0,key);

        for (int i = 0; i < encrypted.length(); i++) {
            char currChar = encrypted.charAt(i);
            // Check lowerCase or upperCase
            if (Character.isLowerCase(currChar)) {
                int idx = alphabetLowerCase.indexOf(currChar);
                if (idx != -1) {
                    char newChar = shiftedAlphabetLowerCase.charAt(idx);
                    encrypted.setCharAt(i, newChar);
                }
            }
            else {
                int idx = alphabetUpperCase.indexOf(currChar);
                if (idx != -1) {
                    char newChar = shiftedAlphabetUpperCase.charAt(idx);
                    encrypted.setCharAt(i, newChar);
                }
            }
        }
        return encrypted.toString();
    }

    public String encryptTwoKeys(String input, int key1, int key2) {
        StringBuilder encrypted = new StringBuilder(input);
        int numLocation = 0;

        // Alphabet
        String alphabetUpperCase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String alphabetLowerCase = "abcdefghijklmnopqrstuvwxyz";
        // Compute the shifted alphabet for key 1
        String shiftedAlphabetUpperCase1 = alphabetUpperCase.substring(key1) + alphabetUpperCase.substring(0,key1);
        String shiftedAlphabetLowerCase1 = alphabetLowerCase.substring(key1) + alphabetLowerCase.substring(0,key1);
        
        String shiftedAlphabetUpperCase2 = alphabetUpperCase.substring(key2) + alphabetUpperCase.substring(0,key2);
        String shiftedAlphabetLowerCase2 = alphabetLowerCase.substring(key2) + alphabetLowerCase.substring(0,key2);


        for (int k = 0; k < encrypted.length(); k ++) {
            if (numLocation % 2 == 0) {
                char currChar = encrypted.charAt(k);  
                if (Character.isLowerCase(currChar)) {
                    int idx = alphabetLowerCase.indexOf(currChar);
                    if (idx != -1) {
                        char newChar = shiftedAlphabetLowerCase1.charAt(idx);
                        encrypted.setCharAt(k, newChar);
                    }
                }
                else {
                    int idx = alphabetUpperCase.indexOf(currChar);
                    if (idx != -1) {
                        char newChar = shiftedAlphabetUpperCase1.charAt(idx);
                        encrypted.setCharAt(k, newChar);
                    }
                }
            }
            else {
                char currChar = encrypted.charAt(k);  
                if (Character.isLowerCase(currChar)) {
                    int idx = alphabetLowerCase.indexOf(currChar);
                    if (idx != -1) {
                        char newChar = shiftedAlphabetLowerCase2.charAt(idx);
                        encrypted.setCharAt(k, newChar);
                    }
                }
                else {
                    int idx = alphabetUpperCase.indexOf(currChar);
                    if (idx != -1) {
                        char newChar = shiftedAlphabetUpperCase2.charAt(idx);
                        encrypted.setCharAt(k, newChar);
                    }
                }
            }
            numLocation ++;
        }
        return encrypted.toString();
    }   

    public void testCaesar() {
        FileResource fr = new FileResource();
        String message = fr.asString();
        
        // ------------------------------------------
        // int key = 15;
        // String encrypted = encrypt(message, key);
        // System.out.println("key is " + key + "\n" + encrypted);
        // ------------------------------------------
        String encrypted = encryptTwoKeys(message, 8 ,21);
        System.out.println("Encrypted " + encrypted);
    }


    public static void main(String[] args) {
        CaesarCipher cp = new CaesarCipher();
        cp.testCaesar();
        
    }
}
