import java.util.List;
import java.util.ArrayList;

/*
List and Queue are interfaces. Stack is a class.
so used new Stack<>();


        List
          ↑
       implements
          ↑
        ArrayList


Why is this useful?

This is the BIG reason.
You can change the implementation without changing most of your code.

ArrayList
List<String> books = new ArrayList<>();

Later:
List<String> books = new LinkedList<>();
 */
public class ListDemo {
    public static void main(String[] args) {

        List<String> books = new ArrayList<>();

        books.add("Java");
        books.add("SQL");
        books.add("Spring");

        System.out.println(books);
    }
}