package twokeys;

public class CaesarCipherTwo {
    private  String alphabet;
    private  String shiftedAlphabet1;
    private  String shiftedAlphabet2;
    private int mainKey1;
    private int mainKey2;

    public CaesarCipherTwo(int key1, int key2) {
        mainKey1 = key1;
        mainKey2 = key2;
        alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        shiftedAlphabet1 = alphabet.substring(key1) + alphabet.substring(0, key1);
        shiftedAlphabet2 = alphabet.substring(key2) + alphabet.substring(0, key2);
    }

    public String encrypt(String input) {
        StringBuilder encrypted = new StringBuilder(input);
        int numLocation = 0;

        for (int k = 0; k < encrypted.length(); k ++) {
            char newChar;
            if (numLocation % 2 == 0) {
                char currChar = encrypted.charAt(k);
                int idx = alphabet.indexOf(Character.toUpperCase(currChar));

                if (idx != -1) {
                    if (Character.isLowerCase(currChar)) {
                        newChar = Character.toLowerCase(shiftedAlphabet1.charAt(idx));
                    }
                    else {
                        newChar = shiftedAlphabet1.charAt(idx);
                    }
                    encrypted.setCharAt(k, newChar);
                }
            }
            else {
                char currChar = encrypted.charAt(k);  
                int idx = alphabet.indexOf(Character.toUpperCase(currChar));
                if (idx != -1) {
                    if (Character.isLowerCase(currChar)) {
                        newChar = Character.toLowerCase(shiftedAlphabet2.charAt(idx));
                    }
                    else {
                        newChar = shiftedAlphabet2.charAt(idx);
                    }
                    encrypted.setCharAt(k, newChar);
                }
            }
            numLocation ++;
        }
        return encrypted.toString();
    }

    public String decrypt(String input) {
        CaesarCipherTwo ccTwo = new CaesarCipherTwo(26 - mainKey1, 26 - mainKey2);
        String message = ccTwo.encrypt(input);
        return message;
    }
}
