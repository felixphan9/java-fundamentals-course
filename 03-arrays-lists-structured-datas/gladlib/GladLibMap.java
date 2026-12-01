import edu.duke.*;
import java.util.*;

public class GladLibMap {
	private ArrayList<String> seenList;
	private ArrayList<String> seenCategories;
	private HashMap<String, ArrayList<String>> myMap;

	
	private Random myRandom;
	
	private static String dataSourceURL = "http://dukelearntoprogram.com/course3/data";
	private static String dataSourceDirectory = "datalong";
	
	public GladLibMap(){
		myMap = new HashMap<String, ArrayList<String>>();
		initializeFromSource(dataSourceDirectory);
		myRandom = new Random();
		seenList = new ArrayList<String>();
		seenCategories = new ArrayList<String>();
	}
	
	public GladLibMap(String source){
		myMap = new HashMap<String, ArrayList<String>>();
		initializeFromSource(source);
		myRandom = new Random();
		seenList = new ArrayList<String>();
		seenCategories = new ArrayList<String>();
	}
	
	private void initializeFromSource(String source) {
		String[] labels = {"country", "color", "noun", "name", "adjective"
			, "animal", "verb", "fruit", "timeframe"};
		
		for(String s : labels) {
			ArrayList<String> list = readIt(source + "/" + s + ".txt");
			myMap.put(s, list);
		}
	}
	
	private String randomFrom(ArrayList<String> source){
		int index = myRandom.nextInt(source.size());
		return source.get(index);
	}
	
	private String getSubstitute(String label) {
		if (label.equals("number")){
			return ""+myRandom.nextInt(50)+5;
		}

		if (!seenCategories.contains(label)) {
			seenCategories.add(label);
		}

		return randomFrom(myMap.get(label));
	}
	
	private String processWord(String w){
		int first = w.indexOf("<");
		int last = w.indexOf(">",first);
		if (first == -1 || last == -1){
			return w;
		}
		String prefix = w.substring(0,first);
		String suffix = w.substring(last+1);
		String sub = getSubstitute(w.substring(first+1,last));
		while (seenList.contains(sub)) {
			sub = getSubstitute(w.substring(first+1,last));
		}
		seenList.add(sub);
		return prefix+sub+suffix;
	}
	
	private void printOut(String s, int lineWidth){
		int charsWritten = 0;
		for(String w : s.split("\\s+")){
			if (charsWritten + w.length() > lineWidth){
				System.out.println();
				charsWritten = 0;
			}
			System.out.print(w+" ");
			charsWritten += w.length() + 1;
		}
	}
	
	private String fromTemplate(String source){
		String story = "";
		if (source.startsWith("http")) {
			URLResource resource = new URLResource(source);
			for(String word : resource.words()){
				story = story + processWord(word) + " ";
			}
		}
		else {
			FileResource resource = new FileResource(source);
			for(String word : resource.words()){
				story = story + processWord(word) + " ";
			}
		}
		return story;
	}
	
	private ArrayList<String> readIt(String source){
		ArrayList<String> list = new ArrayList<String>();
		if (source.startsWith("http")) {
			URLResource resource = new URLResource(source);
			for(String line : resource.lines()){
				list.add(line);
			}
		}
		else {
			FileResource resource = new FileResource(source);
			for(String line : resource.lines()){
				list.add(line);
			}
		}
		return list;
	}
	
	public void makeStory(){
	    System.out.println("\n");
		seenList.clear();
		String story = fromTemplate("data/madtemplate2.txt");

		printOut(story, 60);
		System.out.println("\n\nTotal number of words replaced: " + seenList.size());
	}
	
	public int totalWordsInMap(){
		int sum = 0;
		for (String s : myMap.keySet()) {
			sum += myMap.get(s).size();
		}
		return sum;
	}

	public int totalWordsConsidered(){
		int sum = 0;
		for (int k = 0; k < seenCategories.size(); k++) {
			sum += myMap.get(seenCategories.get(k)).size();
		}
		return sum;
	}

	public static void main(String[] args) {
		GladLibMap gl = new GladLibMap();
		gl.makeStory();
		System.out.println("Total words in Map: " + gl.totalWordsInMap());
	}

}
