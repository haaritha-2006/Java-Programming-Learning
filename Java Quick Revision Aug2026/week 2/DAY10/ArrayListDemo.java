package DAY10;
/*
add()    → ADD
get()    → READ
set()    → REPLACE
remove() → DELETE
size()   → COUNT
 */
import java.util.ArrayList;
public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> books=new ArrayList<>();

        //add()
        books.add("Java");
        books.add("SQL");
        books.add("Spring");
    
        //get()
        System.out.println("the 2nd book:"+books.get(1));

        //size()
        System.out.println("total number of books:"+books.size());

        //print arraylist
        System.out.println(books);

        //set() is used to replace an existing element.
        books.set(1,"MySql");

        //remove() is used to delete an element from an ArrayList.
        books.remove(0);

        //contains()
        System.out.println(books.contains("Java"));

        //for loop
        for(int i = 0; i < books.size(); i++) {
            System.out.println(books.get(i));
        }

        //for each
        for(String book : books) {
            System.out.println(book);
        }

        //isEmpty()-whether array has 0 elements?
        System.out.println(books.isEmpty());

        //clear()- removes all element from arraylist
        books.clear();
    }
    
}