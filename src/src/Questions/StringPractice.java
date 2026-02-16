package Questions;

import java.util.Stack;

public class StringPractice {
    public static void main(String[] args) {
        String str = "a/b//cdef/g///at";
        Stack<Character>st = new Stack<>();

        for(int i = 0; i < str.length(); i++){
            if(st.empty() && str.charAt(i) != '/'){
                st.add(str.charAt(i));
            } else {
                if(str.charAt(i) == '/'){
                    if(!st.empty()) st.pop();
                } else {
                    st.add(str.charAt(i));
                }
            }
        }

        StringBuilder ans = new StringBuilder();

        for(Character c : st){
            ans.append(c);
        }

        System.out.println(ans.toString());
    }
}
