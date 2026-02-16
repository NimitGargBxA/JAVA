package Questions;

import java.util.LinkedHashMap;
import java.util.Map;

public class CountCharsInString {
    public static void main(String[] args) {
        String word = "bbbaaaddcfbb";
        Map<Character, Integer> mpp = new LinkedHashMap<>();

        for(int i = 0; i < word.length(); i++){
            mpp.put(word.charAt(i), mpp.getOrDefault(word.charAt(i), 0) + 1);
        }

        System.out.println(mpp);
    }
}
