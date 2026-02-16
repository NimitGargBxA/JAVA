package Generics;

import java.util.LinkedList;
import java.util.List;

class HashMapCustom {
    List<List<Object[]>> l1 = new LinkedList<>();

    public HashMapCustom() {
        l1.add(new LinkedList<>());
        l1.add(new LinkedList<>());
    }

    public void put(Object k, Object v) {
        int hash = k.hashCode();
        int index = Math.abs(hash % l1.size());
        List<Object[]> bucket = l1.get(index);

        for (Object[] entry : bucket) {
            if (entry[0].equals(k)) {
                entry[1] = v;
                return;
            }
        }
        bucket.add(new Object[] { k, v });
    }

    public Object get(Object k) {
        int hash = k.hashCode();
        int index = Math.abs(hash % 2);
        List<Object[]> bucket = l1.get(index);

        for (Object[] entry : bucket) {
            if (entry[0].equals(k)) {
                return entry[1];
            }
        }
        return null;
    }
}

class Cache {

}

public class CacheManagementSystem {
    public static void main(String[] args) {
        HashMapCustom h = new HashMapCustom();
        h.put(1, 2);
        h.put(2, 3);
        h.put(3, 4);
        h.put(2, 5);

        System.out.println(h.get(2));
    }
}
