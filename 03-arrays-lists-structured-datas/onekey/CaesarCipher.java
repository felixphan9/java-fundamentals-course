package onekey;

public class CaesarCipher {
    private  String alphabet;
    private  String shiftedAlphabet;
    private int mainKey;

    public CaesarCipher(int key) {
        mainKey = key;
        alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        shiftedAlphabet = alphabet.substring(key) + alphabet.substring(0, key);
    }

    public String encrypt(String input) {
        StringBuilder encrypted = new StringBuilder(input);

        for (int i = 0; i < encrypted.length(); i++) {
            char currChar = encrypted.charAt(i);
            char newChar;
            int idx = alphabet.indexOf(Character.toUpperCase(currChar));

            if (idx != -1) {
                if (Character.isLowerCase(currChar)) {
                    newChar = Character.toLowerCase(shiftedAlphabet.charAt(idx));
                }
                else {
                    newChar = shiftedAlphabet.charAt(idx);
                }
                encrypted.setCharAt(i, newChar);
            }
        }
        return encrypted.toString();
    }

    public String decrypt(String input) {
        CaesarCipher cc = new CaesarCipher(26 - mainKey);
        String message = cc.encrypt(input);
        return message;
    }


}
