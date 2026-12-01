import edu.duke.*;

import java.util.*;

public class CodonCount {
    private HashMap<String, Integer> mapCodons;

    public CodonCount(){
        mapCodons = new HashMap<String, Integer>();
    }

    public void buildCodonMap(int start, String dna) {
        mapCodons.clear();
        for (int k = start; k < dna.length(); k+=3) {
            if ( k + 3 > dna.length() - 1 ) {
                break;
            }
            String codon = dna.substring(k, k + 3);
            if (!mapCodons.containsKey(codon)) {
                mapCodons.put(codon,1);
            }
            else {
                mapCodons.put(codon, mapCodons.get(codon) + 1);
            }
        }
    }

    public String getMostCommonCodon() {
        String commonCodon = null;
        int maxValue = 0;
        for (String s : mapCodons.keySet()) {
            if (commonCodon == null) {
                commonCodon = s;
                maxValue = mapCodons.get(commonCodon);
            }
            if ( maxValue < mapCodons.get(s)) {
                commonCodon = s;
                maxValue = mapCodons.get(commonCodon);
            }
        }
        return commonCodon;
    }

    public void printCodonCounts(int start, int end) {
        for (String s : mapCodons.keySet()) {
            if (mapCodons.get(s) >= start && mapCodons.get(s) <= end) {
                System.out.println(mapCodons.get(s) + " " + s );
            }
        }
    }

    public void tester(){
        FileResource fr = new FileResource();
        String s = fr.asString();
        s.toUpperCase();
        String commonString = null;
        // -------------------------------------------------------------
        int start = 0;
        System.out.println("Reading frame starting with " + start);
        buildCodonMap(start, s);
        System.out.println("Number of Unique codons: " + mapCodons.size());
        commonString = getMostCommonCodon();
        System.out.println("Most Common codon: " + commonString + " " + mapCodons.get(commonString));
        printCodonCounts(7, 7);

        start = 1;
        System.out.println("Reading frame starting with " + start);
        buildCodonMap(start, s);
        System.out.println("Number of Unique codons: " + mapCodons.size());
        commonString = getMostCommonCodon();
        System.out.println("Most Common codon: " + commonString + " " + mapCodons.get(commonString));
        printCodonCounts(6, 6);

        start = 2;
        System.out.println("Reading frame starting with " + start);
        buildCodonMap(start, s);
        System.out.println("Number of Unique codons: " + mapCodons.size());
        commonString = getMostCommonCodon();
        System.out.println("Most Common codon: " + commonString + " " + mapCodons.get(commonString));
        printCodonCounts(4, 4);
    }

    public static void main(String[] args) {
        CodonCount cc = new CodonCount();
        cc.tester();
    }
}
