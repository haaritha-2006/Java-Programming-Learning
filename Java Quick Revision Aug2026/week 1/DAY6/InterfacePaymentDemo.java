/*
interface
    ↓
creates a RULE

implements
    ↓
class accepts the RULE

class
    ↓
provides the actual method body
*/
package DAY6;

interface Payment{
    public void pay();
}
class UPI implements Payment{
    public void pay(){
        System.out.println("Payment through UPI");
    }
}
class CreditCard implements Payment{
    public void pay(){
        System.out.println("Payment through CreditCard");
    }
}


public class InterfacePaymentDemo {
    public static void main(String[] args) {
        UPI u=new UPI();
        u.pay();

        CreditCard c=new CreditCard();
        c.pay();
    }
    
}