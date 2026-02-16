package Exception_Handling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class EHPractice8 {
    public static void main(String[] args) throws IOException {
        try ( FileReader fr = new FileReader("Test_Files/demo.txt"))  {
            System.out.println(fr);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
