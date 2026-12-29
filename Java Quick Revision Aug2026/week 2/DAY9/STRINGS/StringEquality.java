package STRINGS;

public class StringEquality {
    public static void main(String[] args) {
        String a = "Java";
        String b = "Java";
        String c = new String("Java");

 /* belongs to same string pool
       a ─────┐
       ↓
    "Java"
      ↑
      b ─────┘

      new String() creates a separate object.
*/

//== checks whether two references point to the same object.
        System.out.println(a == b);
        System.out.println(a == c);

//equals() checks whether the String contents are equal.
        System.out.println(a.equals(b));
        System.out.println(a.equals(c));
    }
}