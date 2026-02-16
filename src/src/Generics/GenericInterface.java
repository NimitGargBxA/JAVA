package Generics;

interface Generics<E> {
    void setId(E element);
    E getId();
}

class GenericInterface1 implements Generics<String> {
    private String id;

    @Override
    public void setId(String element){
        this.id = element;
    }

    @Override
    public String getId(){
        return id;
    }
}

class GenericInterface2 implements Generics<Integer> {
    private Integer id;

    @Override
    public void setId(Integer element){
        this.id = element;
    }

    @Override
    public Integer getId(){
        return id;
    }
}

public class GenericInterface {
    public static void main(String[] args) {
        GenericInterface1 gi1 = new GenericInterface1();
        gi1.setId("E101");
        System.out.println(gi1.getId());

        GenericInterface2 gi2 = new GenericInterface2();
        gi2.setId(101);
        System.out.println(gi2.getId());
    }
}