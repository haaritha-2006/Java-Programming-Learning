package DAY8; 

/*
| Concept   | Meaning                                                                                       |
| --------- | --------------------------------------------------------------------------------------------- |
| `try`     | Put risky code here                                                                           |
| `catch`   | Handle an exception                                                                           |
| `finally` | Executes after `try/catch`                                                                    |
| `throw`   | **You intentionally throw an exception**                                                      |
| `throws`  | **Declares that a method may throw an exception and passes the responsibility to the caller** |

 */

public class ExceptionHandlingDemo{
    public static void main(String[] args) {
        int a=10;
        int b=0;
        try{
            int c=a/b;
            System.out.println(c);
            System.out.println("program finished");
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }
}