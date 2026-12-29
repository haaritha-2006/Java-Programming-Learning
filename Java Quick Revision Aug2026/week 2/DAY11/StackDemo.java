import java.util.Stack;
/*
| Method     | Meaning                           |
| ---------- | --------------------------------- |
| `push()`   | Add element to top                |
| `pop()`    | Remove top element                |
| `peek()`   | View top element without removing |
| `empty()`  | Check whether stack is empty      |
| `search()` | Search an element                 |
| `size()`   | tells how many elements are currently 
               inside,not how many were originally added.|
*/

public class StackDemo {
    public static void main(String[] args) {
        Stack<String>books=new Stack<>();

        //push() - add to top element
        books.push("Romeo Juliet");
        books.push("My Fault");
        books.push("Harry Potter");

        //pop()- remove top element
        books.pop();

        //print
        System.out.println(books);

        //peek() - View top element without removing
        System.out.println("top element: "+books.peek());

        //empty()
//If stack has elements: false
//If stack has no elements:true
        System.out.println(books.empty());

        //search() - tells you the position of an element from the TOP.
// 1st element=postion 1 so it return 1 not 0
        System.out.println(books.search("Romeo Juliet"));

//if element not in stack , it returns -1
        System.out.println(books.search("Python"));
        
        //size()
        System.out.println(books.size());
    }
}
/*
| Method     | Your usage              | Result                                   |
| ---------- | ----------------------- | ---------------------------------------- |
| `push()`   | Add 3 books             | `[Romeo Juliet, My Fault, Harry Potter]` |
| `pop()`    | Removes `Harry Potter`  | `[Romeo Juliet, My Fault]`               |
| `peek()`   | Views top               | `My Fault`                               |
| `empty()`  | Checks empty            | `false`                                  |
| `search()` | Finds position from TOP | `Romeo Juliet → 2`                       |
| `search()` | Missing element         | `Python → -1`                            |
| `size()`   | count                   |    2
 */