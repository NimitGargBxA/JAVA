package PracticeQuestions;

import java.util.Optional;

public class OptionalPractice {
    public static Optional<String> findUsernameById(int id){
        if(id == 1) return Optional.of("Nimit");
        return Optional.empty();
    }

    public static void main(String[] args) {
        String name = findUsernameById(1).orElse("Guest");
        System.out.println(name);
    }
}
