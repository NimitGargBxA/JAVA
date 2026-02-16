package OOPS;

import java.util.ArrayList;
import java.util.List;

final class Animal {
    final int age = 10;
    final List<String> friends = new ArrayList<>();
}

public class OOPSPractice {
    public static void main(String[] args) {
        Animal a = new Animal();
//        a.age = 11;
        a.friends.add("Bunny");
        for(int i = 0; i < a.friends.size(); i++){
            System.out.println(a.friends.get(i));
        }
    }
}
