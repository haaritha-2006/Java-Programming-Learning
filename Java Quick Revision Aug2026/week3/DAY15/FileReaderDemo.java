import java.io.File;
import java.io.FileReader;
import java.io.IOException;
/*
FileReader → reads data from a file.
read() → reads one character at a time.
read() returns int.
-1 → End Of File.
(char)data → converts int to char.
while → continues until -1.
close() → closes the reader.
*/
public class FileReaderDemo {
    public static void main(String[] args) throws IOException{
        FileReader fr=new FileReader("std1.txt");
        int data;
        while((data=fr.read())!=-1){
            System.out.print((char)data);
        }
        
    }
}
