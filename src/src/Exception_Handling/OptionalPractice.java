package Exception_Handling;

import java.util.Optional;

public class OptionalPractice {
    public static String solve(){
        return null;
    }

    public static void main(String[] args) {
        String ans;
        ans = solve();
        try {
            // System.out.println(ans.charAt(0));
            Optional<String> res = Optional.ofNullable(ans);
            System.out.println(res.isPresent());
        } catch (NullPointerException e){
            System.out.println("Value is null!");
        }
    }
}
