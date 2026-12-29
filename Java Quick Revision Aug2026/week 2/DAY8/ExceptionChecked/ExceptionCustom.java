package DAY8.ExceptionChecked;

/*
new InvalidAgeException("Age must be 18 or above")
                    │
                    ↓
        InvalidAgeException constructor
                    │
             msg = "Age must
                   be 18 or above"
                    │
                    ↓
              super(msg)
                    │
                    ↓
            Parent Exception
                    │
                    ↓
       message is stored in
       the exception object
*/
class InvalidAgeException extends Exception{
    public InvalidAgeException(String msg){
        super(msg);
    }
}
public class ExceptionCustom {
    //declare this method may throw exception
    static void checkAge(int age) throws InvalidAgeException{
        if(age<18){
            //declare exception class 
            throw new InvalidAgeException("must be age must be above 18");
        }
        System.out.println("eligible");
    }
    public static void main(String[] args) {
        try{
            checkAge(15);
        }catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }
        
    }
}
