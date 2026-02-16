package Questions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class LLPractice {
    public static void main(String[] args) {
        LinkedList<Integer> l1 = new LinkedList<>();
        l1.add(1);
        l1.add(3);
        l1.add(5);
        l1.add(7);

        LinkedList<Integer> l2 = new LinkedList<>();
        l2.add(2);
        l2.add(4);
        l2.add(6);
        l2.add(8);

        l1.addAll(l2);

        Collections.sort(l1);
        System.out.println(l1);

        System.out.println(Collections.binarySearch(l1, 3));

        List<String> l4 = new ArrayList<>();
        l4.add("ABCD");
        l4.add("BCD");
        l4.add("AEF");

        System.out.println(Collections.max(l4));
    }
}
