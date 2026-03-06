package Questions;

import java.util.LinkedList;
import java.util.List;

class HashMapCustom {
    private final List<List<Object[]>> buckets;

    public HashMapCustom(int initialCapacity) {
        buckets = new LinkedList<>();
        for (int i = 0; i < initialCapacity; i++) {
            buckets.add(new LinkedList<>());
        }
    }

    public void put(Object k, Object v) {
        int hash, index;
        if (k == null) {
            index = 0;
        } else {
            hash = k.hashCode();
            index = Math.abs(hash % buckets.size());
        }
        List<Object[]> bucket = buckets.get(index);

        for (Object[] entry : bucket) {
            if (k == null ? entry[0] == null : entry[0].equals(k)) {
                entry[1] = v;
                return;
            }
        }
        bucket.add(new Object[]{k, v});
    }

    public Object get(Object k) {
        int hash, index;
        if (k == null) {
            index = 0;
        } else {
            hash = k.hashCode();
            index = Math.abs(hash % buckets.size());
        }
        List<Object[]> bucket = buckets.get(index);

        for (Object[] entry : bucket) {
            if (k == null ? entry[0] == null : entry[0].equals(k)) {
                return entry[1];
            }
        }
        return null;
    }
}

public class CustomHashMap {
    static void main(String[] args) {
        HashMapCustom h = new HashMapCustom(16);
        h.put(1, 2);
        h.put(2, 3);
        h.put(3, 4);
        h.put(2, 5);
        h.put(null, "first");
        h.put(null, "second");

        System.out.println(h.get(2));
        System.out.println(h.get(null));
    }
}
