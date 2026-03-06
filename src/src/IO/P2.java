package src.IO;

import java.io.IOException;
import java.util.Scanner;

public class P2 {
    public static int readMethod() throws IOException {
        int asc = System.in.read();
        if (asc == '\r' && asc == '\n') {
            ;
        }
        return asc;
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        sc.nextLine();
        System.out.println("Enter Data:");
        int count = 0;
        while(true){
            int asc = readMethod();
            System.out.println(++count + "\t" + asc + "\t" + (char)asc);
            if(asc == '*') break;
        }
        System.out.println("\nAFTER LOOP");
        while(true){
            int asc = readMethod();
            System.out.println(asc + "\t" + (char)asc);
            if(asc == 10) break;
        }
    }
}
