package breakingcaesarcipher;

import edu.duke.FileResource;

public class WordLengths {

    public void countWordLengths(FileResource resource, int[] counts) {
        
        for (String word : resource.words()) {
            int wordLengths = word.length();
            // Bỏ qua nếu là chuỗi rỗng
            if (wordLengths == 0) {
                continue;
            }

            char ch = word.charAt(0);
            if (!Character.isLetter(ch)) {
                wordLengths --;
            }

            ch = word.charAt(word.length() - 1);
            if (word.length() > 1 & !Character.isLetter(ch)) {
                wordLengths --;
            }
            if (wordLengths >= 30) {
                counts[30]++;
            }
            else if (wordLengths > 0) { // Đảm bảo độ dài > 0 mới cộng vào mảng
                counts[wordLengths]++;
            }
        }
    }
    
    public void testCountWordLengths(){
        FileResource fr = new FileResource();
        int[] counts = new int[31];
        countWordLengths(fr, counts);
        for (int k = 0; k < counts.length; k ++) {
            if (counts[k] > 0)
                System.out.println("Word length at index " + k + "\t" + counts[k]);
        }
        int maxIndex = indexOfMax(counts);
        System.out.println("index of Max " + maxIndex);
    }

    public int indexOfMax(int[] values) {
        int max = 0;
        int indexMax = 0;
        for (int k = 0 ; k < values.length; k ++) {
            if (max < values[k]) {
                max = values[k];
                indexMax = k;
            }
        }
        return indexMax;
    }



    public static void main(String[] args) {
        WordLengths cp = new WordLengths();

        //-----------------------------------
        cp.testCountWordLengths();
        // cp.countShakespeare();
        // cp.simpleSimulate(100000);
        // cp.simulate(100000);
        // String text = cp.decrypt("Pi cddc qt xc iwt rdcutgtcrt gddb lxiw ndjg wpi dc udg p hjgegxht epgin. NTAA ADJS!");
        // System.out.println("Text: " + text);
        // cp.eyeballDecrypt("Pi cddc qt xc iwt rdcutgtcrt gddb lxiw ndjg wpi dc udg p hjgegxht epgin. NTAA ADJS!");
    }
}

