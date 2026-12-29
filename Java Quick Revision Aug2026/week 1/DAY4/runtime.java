package DAY4;
/*
The JVM decides which method to call 
while the program is running.
*/
class Animal{
    void sound(){
        System.out.println("animal makes sound");
    }
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("dog barks");
    }
}
class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("cat meows");
    }
}
public class runtime {
    public static void main(String[] args) {
        Animal a;

        a = new Dog();
        a.sound();

        a = new Cat();
        a.sound();
}
}
//  print dog barks bcz the reference depends on object 
//Animal a=new Dog(); here it calls dog's sound()method
