package DAY3;

class Animal1 {

    String name = "Tiger";

    void eat() {
        System.out.println("Eating");
    }
}

class Dog1 extends Animal1 {

    String name = "Tommy";
}

public class OverridingString {

    public static void main(String[] args) {

        Dog1 d = new Dog1();

        System.out.println(d.name);// dog overrides animal name
        d.eat();
    }
 }
 //output:
// Tommy
// Eating