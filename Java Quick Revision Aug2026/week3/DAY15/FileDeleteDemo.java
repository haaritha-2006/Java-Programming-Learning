import java.io.File;
/*
delete() → deletes the file.
returns true  → deletion successful.
returns false → file doesn't exist / deletion failed.
*/
public class FileDeleteDemo {
    public static void main(String[] args) {

        File f = new File("std1.txt");

        if (f.delete()) {
            System.out.println("File deleted");
        } else {
            System.out.println("File not found");
        }
    }
}