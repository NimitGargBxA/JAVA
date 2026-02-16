package PracticeQuestions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollectionsPractice {
    static void main(String[] args) {
        String sentence = "java is fun and java is powerful";
        List<String> words = List.of(sentence.split(" "));
        Map<String, Integer> mpp = new HashMap<>();
        for (String word : words) {
            mpp.put(word, mpp.getOrDefault(word, 0) + 1);
        }
        for(Map.Entry<String, Integer> e: mpp.entrySet()){
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}
