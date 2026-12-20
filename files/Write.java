package files;

import java.io.*;

public class Write {
    public static void main(String[] args) {
        try (FileWriter w = new FileWriter("myfile.txt")) {
            w.write("Files in Java are seriously good!!");
            System.out.println("Successfully written.");
        } catch (IOException e) {
            System.out.println("An error has occurred.");
            e.printStackTrace();
        }
    }
}