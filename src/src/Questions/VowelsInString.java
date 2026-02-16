package Questions;

import java.util.HashMap;
import java.util.Map;

public class VowelsInString {
    public static void main(String[] args) {
        String word = "I am nimit";
        word = word.toLowerCase();

        Map<Character, Integer> vowels = new HashMap<>();

        for(int i = 0; i < word.length(); i++){
            vowels.put(word.charAt(i), vowels.getOrDefault(word.charAt(i), 0) + 1);
        }

        for(Character c : vowels.keySet()){
            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                System.out.println(c + ":" + vowels.getOrDefault(c, 0));
            }
        }
    }
}
