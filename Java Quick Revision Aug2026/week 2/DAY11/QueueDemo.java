//FIFO = First In, First Out

//Queue is an interface: so it uses linkedlist
/*
offer()     = add
poll()      = remove first
peek()      = see first
isEmpty()   = check empty
size()      = tells how many elements are currently inside, 
              not how many were originally added.
*/
import java.util.Queue;
import java.util.LinkedList;
public class QueueDemo {
    public static void main(String[] args) {
        Queue<String> customers=new LinkedList<>();

        //offer() - add at last
        customers.offer("Haaritha");
        customers.offer("Adrian");
        customers.offer("Noah");

        //poll() - remove first
        customers.poll();

        //peek() - to view first element
        customers.peek();

        //isEmpty()
        customers.isEmpty();

        //size() - count element
        customers.size();

        //print
        System.out.println(customers);
    }
}
