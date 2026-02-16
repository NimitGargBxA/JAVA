package Exception_Handling;

import java.io.FileReader;
import java.io.IOException;

public class EHPractice7 {
    public static void main(String[] args) throws IOException {
        try {
            try (FileReader fr = new FileReader("Test_Files/demo.txt")) {
                System.out.println(fr.hashCode());
                System.out.println("Exception Handling!");
            } catch (RuntimeException e) {
                throw new RuntimeException(e);
            } 
        } catch (IOException e) {
            throw new IOException(e.getMessage());
        }
    }
}
