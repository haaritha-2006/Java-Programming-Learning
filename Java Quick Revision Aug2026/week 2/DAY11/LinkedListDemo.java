import java.util.LinkedList;

/*ArrayList is generally preferred when we frequently access elements
by index, while LinkedList can be useful when frequent insertions
 and removals are needed, especially near the ends.
 */

/*
Both implement → List

So both can do:

add()
get()
set()
remove()
size()
contains()

LinkedList additionally gives you convenient:

addFirst()
addLast()
getFirst()
getLast()
removeFirst()
removeLast()
*/ 
public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> lang = new LinkedList<>();
        lang.add("Java");
        lang.add("Python");

        // addFirst()
        lang.addFirst("C");

        // addLast()
        lang.addLast("JavaScript");

        // getFirst()
        lang.getFirst();

        // getLast()
        lang.getLast();

        // removeFirst()
        lang.removeFirst();

        // removeLast()
        lang.removeLast();

        //INSERTION
        lang.add(2,"MySql");
        
        System.out.println("First: " + lang.getFirst());
        System.out.println("Last: " + lang.getLast());
        System.out.println(lang);
    }
}