package DAY4;

/*
The compiler decides which method to call before
the program runs.
 */
class calculator{
    void add(int a,int b){
        System.out.println(a+b);
    }
    void add(int a,int b,int c){
        System.out.println(a+b+c);
    }
}
public class compiletime {
    public static void main(String[] args) {
        calculator c=new calculator();
        c.add(10,20);
        c.add(10,20,30);
    }
}
