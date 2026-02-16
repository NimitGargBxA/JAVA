package Questions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayPractice {
    public static void main(String[] args) {
        List<Integer> l1 = new ArrayList<>();
        l1.add(1);
        l1.add(2);
        l1.add(3);



        List<Integer>l2 = Arrays.asList(1, 2, 3);
        l2.add(1); // Error - Unsupported Operation
        l2.remove(0); // Error - Unsupported Operation
    }
}
