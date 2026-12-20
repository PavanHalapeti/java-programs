package files;

import java.io.*;
import java.util.Scanner;

public class read {
    public static void main(String[] args) {
        try (Scanner r = new Scanner(new File("myfile.txt"))) {
            while (r.hasNextLine()) System.out.println(r.nextLine());
        } catch (FileNotFoundException e) {
            System.out.println("An error has occurred.");
            e.printStackTrace();
        }
    }
}