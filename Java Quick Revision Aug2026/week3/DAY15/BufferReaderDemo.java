import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
public class BufferReaderDemo {
    public static void main(String[] args) throws IOException {
        FileReader fr=new FileReader("std1.txt");
        BufferedReader br=new BufferedReader(fr);
        String line;
        while((line=br.readLine())!=null){
            System.out.println(line);
        }
    }
}
/*
File
 ↓
File class              → represent/create file
 ↓
FileWriter              → write data
 ↓
FileReader              → read character
 ↓
BufferedReader          → read line

FileWriter("file.txt")       → overwrite
FileWriter("file.txt", true) → append

fr.read()                    → 1 character
br.readLine()                → 1 line
-1                           → EOF for read()
null                         → EOF for readLine()
*/