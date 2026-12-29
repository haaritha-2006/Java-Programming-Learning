package DAY3;

class Employee {

    final void work() {
        System.out.println("Employee is working");
    }
}

class Manager extends Employee {
    // @Override
    // void work() {
    //     System.out.println("Manager is working");
    //} uncomment this line to show error as final method cannot override
}

public class finalmethod {

    public static void main(String[] args) {

        Manager m = new Manager();

        m.work();

    }
}