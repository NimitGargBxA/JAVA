package Exception_Handling;

import java.util.Scanner;

class PasswordException extends Exception {
    public PasswordException(String message) {
        super(message);
    }
}

public class EHPractice5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password = sc.next();

        try (sc) {
            if(password.length() < 6){
                throw new PasswordException("Password length should be at least 6 characters.");
            }
        } catch(PasswordException p){
            System.out.println(p.getMessage());
        }
    }
}
