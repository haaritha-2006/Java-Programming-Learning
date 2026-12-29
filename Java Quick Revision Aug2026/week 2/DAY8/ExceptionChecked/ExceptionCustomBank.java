package DAY8.ExceptionChecked;
class InvalidBalanceException extends Exception{
    public InvalidBalanceException(String msg){
        super(msg);
    }
}
public class ExceptionCustomBank {
    static void checkBalance(double amount)throws InvalidBalanceException{
        if(amount<0){
            throw new InvalidBalanceException("Balance cannot be less than zero");
        }
        System.out.println("balance is "+amount);
    }
    public static void main(String[] args) {
        try{
            checkBalance(0);
        }
        catch(InvalidBalanceException e){
            System.out.println(e.getMessage());
        }
    }

}
