package Exception_Handling;

public class EHPractice2 {

    public static void solve() throws Exception{
        int a;
        try {
           a = 6; 
           System.out.println(a);
        //    return;
           System.exit(a);
        } catch (Exception e){
            throw new Exception(e.getMessage());
        } finally {
            a = 5;
            System.out.println(a);
        }
    }

    public static void main(String[] args) throws Exception {
        solve();
    }
}
