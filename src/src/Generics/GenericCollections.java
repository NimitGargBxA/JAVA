package Generics;

import java.util.Arrays;

class User {
    private final String name;
    private final int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "User{name='" + name + "', age=" + age + "}";
    }
}

class NewClass extends User{

    public NewClass(String name, int age) {
        super(name, age);
    }
}

class UserNew {
    private final String name;
    private final int age;

    public UserNew(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "UserNew{name='" + name + "', age=" + age + "}";
    }
}

class GenericList<E> {
    private int size;
    private E[] arr;
    private int capacity;

    GenericList() {
        this.size = 0;
        this.capacity = 10;
        this.arr = (E[]) new Object[capacity];
    }

    public void add(E element) {
        if (size == capacity) {
            createNewArray();
        }
        arr[size++] = element;
    }

    public void remove(int index) throws Exception {
        if (index < 0 || index >= size) {
            throw new Exception("Index Out of Bounds.");
        }
        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[--size] = null;

        if (size == capacity / 2 && capacity % 2 == 0) {
            reduceArray();
        }
    }

    public E get(int index) throws Exception {
        if (index < 0 || index >= size) {
            throw new Exception("Index Out of Bounds.");
        }
        return arr[index];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void createNewArray() {
        capacity = capacity * 2;
        E[] newArr = (E[]) new Object[capacity];
        System.arraycopy(arr, 0, newArr, 0, size);
        arr = newArr;
    }

    public void reduceArray() {
        capacity = capacity / 2;
        E[] newArr = (E[]) new Object[capacity];
        System.arraycopy(arr, 0, newArr, 0, size);
        arr = newArr;
    }

    public int size() {
        return this.size;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return "GenericList{" +
                "arr=" + Arrays.toString(arr) +
                '}';
    }

    public void iterator() {
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public boolean equals(E a, E b){
        return a == b;
    }

    public  void printUsers(GenericList<? super NewClass > list) throws Exception {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
}

public class GenericCollections {
    public static void main(String[] args) throws Exception {
        GenericList<Integer> list = new GenericList<Integer>();

        System.out.println("List size : " + list.size() + " Capacity : " + list.getCapacity());
        list.add(1);
        System.out.println("List size : " + list.size() + " Capacity : " + list.getCapacity());
        
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        
        System.out.println("List size : " + list.size() + " Capacity : " + list.getCapacity());
        list.remove(1);
        System.out.println("List size : " + list.size() + " Capacity : " + list.getCapacity());
        
        list.add(7);
        list.add(8);
        list.add(9);
        list.add(10);
        
        System.out.println("List size : " + list.size() + " Capacity : " + list.getCapacity());
        list.add(11);
        
        System.out.println("List size : " + list.size() + " Capacity : " + list.getCapacity());
        list.add(12);
        
        System.out.println("List size : " + list.size() + " Capacity : " + list.getCapacity());
        list.remove(1);
        
        System.out.println("List size : " + list.size() + " Capacity : " + list.getCapacity());
        list.remove(2);
        
        System.out.println("List size : " + list.size() + " Capacity : " + list.getCapacity());
        System.out.println(list);
        list.iterator();
        System.out.println();
        
        System.out.println("List is Empty? " + list.isEmpty());




        System.out.println("------------------------------------------------------");

        GenericList<User> userList = new GenericList<User>();

        userList.add(new User("A", 25));
        userList.add(new User("B", 30));
        userList.add(new User("C", 28));

        GenericList<UserNew> userNewList = new GenericList<UserNew>();

        userNewList.add(new UserNew("A", 25));
        userNewList.add(new UserNew("B", 30));
        userNewList.add(new UserNew("C", 28));

        System.out.println("List size : " + userList.size() + " Capacity : " + userList.getCapacity());

        userList.iterator();
        System.out.println();

        GenericList<User> ul = new GenericList<User>();
        System.out.println("--------------------------------------------------------------------------------------");
//        ul.printUsers(userList);
        list.printUsers(userList);
//        list.printUsers(userNewList);
    }
}
