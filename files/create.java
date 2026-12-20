package files;

import java.io.*;

public class create {
    public static void main(String[] args) {
        try {
            File f = new File("myfile.txt");
            System.out.println(f.createNewFile() ? "File created: " + f.getName() : "File already exists.");
        } catch (IOException e) {
            System.out.println("An error has occurred.");
            e.printStackTrace();
        }
    }
}