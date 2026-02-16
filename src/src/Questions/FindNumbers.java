package Questions;

import java.util.ArrayList;
import java.util.List;

public class FindNumbers {
    public static void main(String[] args) {
        int[] list1 = {12, 31, 42, 8, 119, 999, 19, 2313, 1, 24};
        List<Integer> ans = new ArrayList<>();
        for (int j : list1) {
            int number = j;
            while (number > 9) {
                number = number / 10;
            }
            if (number == 1) {
                ans.add(j);
            }
        }
        for(int i : ans){
            System.out.println(i);
        }
    }
}
