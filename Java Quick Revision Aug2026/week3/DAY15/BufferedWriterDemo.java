import java.io.*;
public class BufferedWriterDemo {
    public static void main(String[] args) throws IOException{
        FileWriter fw =new FileWriter("std.txt");
        BufferedWriter bw=new BufferedWriter(fw);
        // bw.write("Haaritha");
        // bw.newLine();
        // bw.write("Durga");

        /*
        FileWriter = basic character writing
        BufferedWriter = buffered writing, useful for lots of text/repeated writes */
        for (int i = 1; i <= 1000; i++) {
            bw.write("Student " + i);
            bw.newLine();
        }
        bw.close();
        
    }
}
/*
FileWriter("file")       → overwrite
FileWriter("file", true) → append

read()       → one character
readLine()   → one line
 */
