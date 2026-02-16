package MultiThreading;

import java.util.LinkedList;
import java.util.List;

class Person {
    private final String name;
    private final int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person p = (Person) o;
        return age == p.age && name.equals(p.name);
    }

    @Override
    public int hashCode() {
        return 31 * name.hashCode() + age;
    }
}

class HashMapCustom {
    List<List<Object[]>> l1 = new LinkedList<>();

    public HashMapCustom() {
        l1.add(new LinkedList<>());
        l1.add(new LinkedList<>());
    }

    public synchronized void put(Object k, Object v) {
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

    public synchronized Object get(Object k) {
        int hash = k.hashCode();
        int index = Math.abs(hash % l1.size());
        List<Object[]> bucket = l1.get(index);

        for (Object[] entry : bucket) {
            if (entry[0].equals(k)) {
                return entry[1];
            }
        }
        return null;
    }
}

public class CustomHashMapThreadSafe {
    public static void main() {
        HashMapCustom h = new HashMapCustom();
        Person p1 = new Person("ABC", 20);
        Person p2 = new Person("DEF", 21);
        Person p3 = new Person("GHI", 22);

        Thread t1 = new Thread(() -> h.put(p1, 2));
        Thread t2 = new Thread(() -> h.put(p2, 3));
        Thread t3 = new Thread(() -> h.put(p3, 4));
        Thread t4 = new Thread(() -> System.out.println(h.get(p1)));

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        System.out.println(h.get(p1));
    }
}
