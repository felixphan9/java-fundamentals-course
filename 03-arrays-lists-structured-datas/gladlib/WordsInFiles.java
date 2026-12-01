import edu.duke.*;

import java.io.File;
import java.util.*;

public class WordsInFiles {
    private HashMap<String, ArrayList<String>> myMap;

    public WordsInFiles () {
        myMap = new HashMap<String, ArrayList<String>>();
    }
    
    private void addWordsFromFile(File f) {
        FileResource fr = new FileResource(f);
        for (String s : fr.words()) {
            if (!myMap.containsKey(s)) {
                ArrayList<String> myList = new ArrayList<String>();
                myMap.put(s,myList);
                myMap.get(s).add(f.getName());
            }
            else {
                if (!myMap.get(s).contains(f.getName())) {
                    myMap.get(s).add(f.getName());
                }
            }
        }
    }

    public void buildWordFileMap() {
        myMap.clear();
        DirectoryResource dr = new DirectoryResource();
        for (File f : dr.selectedFiles()) {
            addWordsFromFile(f);
        }
    }

    public int maxNumber() {
        int max = 0;
        for (String s : myMap.keySet()) {
            if (max < myMap.get(s).size()) {
                max = myMap.get(s).size();
            }
        }
        return max;
    }

    public ArrayList<String> wordsInNumFiles (int number) {
        ArrayList<String> wordsList = new ArrayList<String>();
        for (String s : myMap.keySet()) {
            if (myMap.get(s).size() == number) {
                wordsList.add(s);
            }
        }
        return wordsList;
    }

    public void printFilesIn(String word) {
        for (String s : myMap.keySet()) {
            if (s.equals(word)) {
                for (int k = 0; k < myMap.get(s).size(); k ++) {
                    System.out.println(myMap.get(s).get(k));
                }
            }
        }
    }

    public void tester() {
        buildWordFileMap();
        int max = maxNumber();
        System.out.println("How many words: " + myMap.size());
        System.out.println("Maximum number of files words in: " + max);
        ArrayList<String> wordsList = wordsInNumFiles(4);
        System.out.println("How many words in four files " + wordsList.size());
        System.out.println("Files that contain " + myMap.get("tree"));
        // for (int k = 0; k < wordsList.size(); k ++ ) {
        //     System.out.println(wordsList.get(k));
        //     printFilesIn(wordsList.get(k));
        // }
    }

    public static void main(String[] args) {
		WordsInFiles w = new WordsInFiles();
		w.tester();
	}
}
