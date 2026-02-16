package src.IO;
import java.io.*;

public class p3 {
    public static void main(String[] args) {
        File drives[] = File.listRoots();
        for(File f: drives){
            long total = f.getTotalSpace() / 1024 / 1024 / 1024;
            long usable = f.getFreeSpace() / 1024 / 1024 / 1024;
            System.out.println(f + " " + total + " " + usable);
        }

        File file = new File("C:\\");
        File files[] = file.listFiles();
        for(File fi : files){
            System.out.println(fi + " " + fi.isFile() + " " + fi.isDirectory());
        }
    }
}
