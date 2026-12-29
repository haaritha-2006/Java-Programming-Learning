import java.io.File;
import java.io.IOException;
public class FileHandling1{
    public static void main(String[] args)throws IOException {
        File f=new File("std.txt");
        f.createNewFile();
        if (f.exists()) {
        System.out.println("File exists");
        }
    System.out.println(f.getName());
    }
}