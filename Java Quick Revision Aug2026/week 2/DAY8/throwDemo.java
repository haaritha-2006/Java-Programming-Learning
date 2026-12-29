package DAY8;

public class throwDemo {
    public static void main(String[] args) {
        int age = -5;
        if(age<0){

//llegalArgumentException is a class, 
//so you need to create an object using new
        
        throw new IllegalArgumentException("age cannot be negative");
        }
        else{
            System.out.println(age);
        }
    }
}
