package DAY3;
class Animal {

    String name = "Tiger";

    void eat() {
        System.out.println("Eating");
    }
}

class Dog extends Animal {
}

public class inheritanceString{
    public static void main(String[] args) {

        Dog d = new Dog();

        System.out.println(d.name);
        d.eat();
    }
}
/*
output:
Tiger
Eating
*/