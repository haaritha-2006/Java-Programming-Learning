package DAY3;
class Employee{
    void work(){
        System.out.println("Employee is working");
    }
}
class Manager extends Employee{
    @Override
    void work(){
        super.work();
        System.out.println("Manager is working");
    }
}
public class methodoverriding {
    public static void main(String[] args) {
        Manager m=new Manager();
        m.work();
    }
}
/*output:
Employee is working
Manager is working
*/