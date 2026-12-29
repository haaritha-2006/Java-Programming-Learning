import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
/*
FileWriter:
new FileWriter("file.txt")      → overwrites old content
new FileWriter("file.txt",true) → appends to old content
Multiple write() using same writer → writes all content
*/
public class FileWriterDemo{
    public static void main(String[] args) throws IOException {
    FileWriter fw = new FileWriter("std1.txt");
    fw.write("Haaritha 9123");
    fw.close();
    FileWriter fw2 = new FileWriter("std1.txt",true);
    fw2.write("Durga 9999");
    fw2.close();
    }
    
}
