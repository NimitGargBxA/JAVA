package Exception_Handling;

public class EHPractice1 {
    public static void printDetails() throws IndexOutOfBoundsException {
        int[] arr = {1, 2, 3};
        System.out.println(arr[3]);
    }

    public static void solve() throws ArithmeticException {
        try {
           printDetails();
        } catch (IndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
        System.out.println(2/0);
    }

    public static void main(String[] args) {
        try {
            solve();
        } catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }
}
