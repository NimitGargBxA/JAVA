package Exception_Handling;

public class EHPractice9 {

    public static void print() throws ArithmeticException{
        int[] arr = {1, 2, 3, 4};
        System.out.println(arr[0]/0);
    }

    public static void main(String[] args) {
//        try{
//            int[] arr = {1, 2, 3, 4};
//            try {
//                int element = arr[arr.length];
//            }  catch (ArrayIndexOutOfBoundsException e){
//                throw new ArrayIndexOutOfBoundsException("Index is greater than the array size!");
//            }
//            int zero = arr[0]/0;
//        } catch (ArithmeticException e){
//            throw new ArithmeticException("Divide by zero creates exception!");
//        }
        try {
            print();
        } catch (ArithmeticException e){
            throw new ArithmeticException("Divide by zero creates exception!");
        }
    }
}
