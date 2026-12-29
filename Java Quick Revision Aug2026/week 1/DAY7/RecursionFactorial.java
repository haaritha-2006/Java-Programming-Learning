/*
5!
 ↓
5 × 4!
     ↓
     4 × 3!
          ↓
          3 × 2!
               ↓
               2 × 1!
                    ↓
                    1 × 0!
                         ↓
                         1  ← STOP

then it comes back upward:
0! = 1
 ↓
1 × 1 = 1
 ↓
2 × 1 = 2
 ↓
3 × 2 = 6
 ↓
4 × 6 = 24
 ↓
5 × 24 = 120
*/
package DAY7;
import java.util.Scanner;
public class RecursionFactorial {
    static int factorial(int n) {
    if (n == 0) {
        return 1;
    }
    return n * factorial(n - 1);
}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int result=factorial(n);
        System.out.println("factorial="+result);
        sc.close();
    }
}
