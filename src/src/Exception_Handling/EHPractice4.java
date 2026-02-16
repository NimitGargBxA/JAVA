package Exception_Handling;

public class EHPractice4 {
    public static void main(String[] args) {
        try{
            System.out.println(2/0);
        } catch (Exception e){
            System.out.println("Exception is captured.");
        }
    }
}
