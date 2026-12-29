package DAY3;

final class Animal {

    void eat() {
        System.out.println("Eating");
    }
}
/*
class Dog extends Animal {

} */ //uncomment this line to show error as final class cannot inherit
public class finalclass {

    public static void main(String[] args) {

        Animal a = new Animal();

        a.eat();

    }
}