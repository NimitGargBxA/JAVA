package Questions;
import java.util.*;
import java.util.Collections;

public class DNF {
    public static void main(String[] args) {
        // List<Integer> l1 = new ArrayList<>(List.of(0,1,0,1,2,0,1,2));
        // int low = 0, mid = 0, high = l1.size() - 1;

        // while(low <= high && mid <= high){
        //     if(l1.get(mid) == 1){
        //         mid++;
        //     } else if(l1.get(mid) == 0){
        //         Collections.swap(l1, mid, low);
        //         low++;
        //         mid++;
        //     } else {
        //         Collections.swap(l1, high, mid);
        //         high--;
        //     }
        // }
        // System.out.println(l1);

        Integer a = 40;
        Integer b = 40;

        System.out.println(a == b);

        a = 400;
        b = 400;

        System.out.println(a == b);

        a = 127;
        b = 127;

        System.out.println(a == b);

        // Override hashcode and equals method using variables in a object.
    }
}
