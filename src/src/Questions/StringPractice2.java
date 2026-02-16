package Questions;

import java.util.*;

public class StringPractice2 {
    public static void main(String[] args) {
        String str = "abcdef";
        Map<Character, Integer> mpp = new HashMap<>();

        int start = 0, end = 0, count = 0;
        while (end < str.length()) {
            if (mpp.getOrDefault(str.charAt(end), 0) == start) {
                start++;
            } else if (mpp.getOrDefault(str.charAt(end), 0) != 0 && mpp.getOrDefault(str.charAt(end), 0) != start) {
                start = end - 1;
            }
            mpp.put(str.charAt(end), end);
            count = Math.max(count, end - start + 1);
            end++;
        }
        System.out.println(count);
    }
}
