package tellingarandomstory;

import java.util.ArrayList;

import edu.duke.FileResource;

public class CharactersInPlay {
    private ArrayList<String> myNameOfCharacters;
    private ArrayList<Integer> myFreqsOfNames;

    public CharactersInPlay() {
        myNameOfCharacters = new ArrayList<String>();
        myFreqsOfNames = new ArrayList<Integer>();
    }

    public void update(String person) {
        int index = myNameOfCharacters.indexOf(person);
        if (index == -1) {
            myNameOfCharacters.add(person);
            myFreqsOfNames.add(1);
        }
        else {
            int freq = myFreqsOfNames.get(index);
            myFreqsOfNames.set(index, freq + 1);
        }
    }

    public void findAllCharacters() {
        FileResource fr = new FileResource();

        for(String string : fr.lines()){
            while (true) {
                int index = string.indexOf(".");
                if (index == -1) {
                    break;
                }
                String person = string.substring(0, index);
                update(person);
                string = string.substring(index , string.length() - 1);
            }
        }
    }

    public void tester() {
        findAllCharacters();
        charactersWithNumParts(10, 15);
        // for (int k = 0; k < myNameOfCharacters.size(); k++) {
        //     System.out.println(myNameOfCharacters.get(k) + " " + myFreqsOfNames.get(k));
        // }
        // System.out.println("If we only print those with a count greater than 1, then our output is:");
        // for (int k = 0; k < myNameOfCharacters.size(); k++) {
        //     if (myFreqsOfNames.get(k) > 1) {
        //         System.out.println(myNameOfCharacters.get(k) + " " + myFreqsOfNames.get(k));
        //     }
        // }
    }
    
    public void charactersWithNumParts(int num1, int num2) {
        for (int k = 0; k < myNameOfCharacters.size(); k++) {
            if (myFreqsOfNames.get(k) >= num1 && myFreqsOfNames.get(k) <= num2) {
                System.out.println(myNameOfCharacters.get(k) + " " + myFreqsOfNames.get(k));
            }
        }
    }
    
    public static void main(String[] args) {
        CharactersInPlay cp = new CharactersInPlay();
        cp.tester();
    }
}
