package Questions;

public class PalindromeString {
    public static void main(String[] args) {
        String word = "abcbaa";
        int l = 0, r = word.length() - 1;
        boolean ans = true;
        while(l < r){
            if(word.charAt(l) != word.charAt(r)){
                ans = false;
                break;
            }
            l++;
            r--;
        }
        if(ans){
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
