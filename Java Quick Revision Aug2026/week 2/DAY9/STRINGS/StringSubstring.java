package STRINGS;

public class StringSubstring {
    public static void main(String[] args) {
        String s = "JavaBackend";

//Start from index 4 and take everything until the end.
        System.out.println(s.substring(4));

//start index 0 end index is (n-1)
        System.out.println(s.substring(0, 4));

//indexOf() tells you the index/position 
// where a character or word first appears
        System.out.println(s.indexOf("Java"));
        System.out.println(s.indexOf("Backend"));

/*indexOf()
   ↓
found → position
not found → -1
*/
        System.out.println(s.indexOf("Python"));

//indexOf("a") gives 1, not the second a at index 3, 
// because indexOf() returns the first occurrence.
        System.out.println(s.indexOf("a"));

//replace() method
        String s1 = "Java is easy";
        System.out.println(s1.replace("easy", "powerful"));

//trim() removes spaces from the beginning and end of a String.
//does not remove spaces between words.
        String s2 = "   Java Backend   ";
        System.out.println(s2.trim());

//split() is used to break a String into multiple parts.
        String s3="Java Programming";
        String word[]=s3.split(" ")
        for (String x : word){
            System.out.println(x);
        } 
    }
}
