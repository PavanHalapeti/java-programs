package files;

import java.io.File;

public class Delete {
    public static void main(String[] args) {
        File f = new File("myfile.txt");
        System.out.println(f.delete() ? "The deleted file is : " + f.getName() : "Failed in deleting the file.");
    }
}