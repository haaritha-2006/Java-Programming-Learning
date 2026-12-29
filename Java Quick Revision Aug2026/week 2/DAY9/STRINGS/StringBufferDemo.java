package STRINGS;
/*

String
   ↓
Immutable
----------------------
StringBuilder
   ↓
Mutable + faster
   ↓
Not synchronized
-----------------------
StringBuffer
   ↓
Mutable + synchronized
   ↓
Generally slower

note:
StringBuilder and StringBuffer are mutable classes used to modify 
character sequences. 
StringBuilder is generally faster but not thread-safe,
 while StringBuffer is synchronized and thread-safe.
*/

public class StringBufferDemo {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Java");

        sb.append(" Backend");
        sb.insert(0, "Core ");
        sb.reverse();

        System.out.println(sb);
    }   
}
