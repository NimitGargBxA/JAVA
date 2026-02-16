package Exception_Handling;

import java.util.Scanner;

class EmailException extends Exception {
    public EmailException(String message) {
        super(message);
    }
}

public class EHPractice6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        try (sc) {
            String email = sc.next();
            if(!email.contains("@")){
                throw new EmailException("Email is not valid.");
            }
        } catch(EmailException e) {
            System.out.println(e.getMessage());
        }
    }
}
