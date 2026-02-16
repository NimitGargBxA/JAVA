package Exception_Handling;

import java.util.Scanner;

class OverAgeException extends RuntimeException {
    public OverAgeException(String message) {
        super(message);
    }
}

class UnderAgeException extends Exception {
    public UnderAgeException(String message) {
        super(message);
    }
}

public class EHPractice10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (sc) {
            int age = sc.nextInt();
            if (age < 18) {
                throw new UnderAgeException("Error: Under age limit!");
            } else if (age > 80) {
                throw new OverAgeException("Error: Over age limit!");
            } else {
                System.out.println("Success!");
            }
        } catch (UnderAgeException e) {
            System.out.println("UnderAge: " + e.getMessage());
        } catch (OverAgeException e) {
            System.out.println("OverAge: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
