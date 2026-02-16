package Generics;

import java.util.ArrayList;
import java.util.List;

public class GenericMethods {
    public static <T> List<T> printArray(T[] array){
        List<T> ans = new ArrayList<>();
        for(T element : array){
            ans.add(element);
            System.out.println(element);
        }
       return ans;
    }

    static void main(String[] args) {
        Integer[] arr = {1, 2, 4};
        String[] strArr = {"abc", "def", "ghi"};

        List<Integer> ans1 = printArray(arr); // we cannot use primitive data types for this. We need Classes.
        List<String> ans2 = printArray(strArr);

        System.out.println(ans1);
        System.out.println(ans2);
    }
}
