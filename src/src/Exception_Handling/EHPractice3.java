package Exception_Handling;

import java.util.Scanner;

public class EHPractice3 {
    public static void solve (int number, int ans){
        try {
            if(number != ans){
                throw new NumberFormatException("Guessed number is incorrect, enter again");
            } else {
                System.out.println("You Guessed the number correctly!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            solve(number, ans);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        solve(number, 5);
    }
}
