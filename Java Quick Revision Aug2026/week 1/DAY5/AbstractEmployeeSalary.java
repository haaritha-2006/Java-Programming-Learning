abstract class EmployeeSalary{
    double salary;
    abstract void salarycalc();
    void displaysalary(){
        System.out.println("salary is "+salary);
    }
}
class FullTime extends EmployeeSalary{
    public FullTime(double salary){
        this.salary=salary;
    }
        @Override
        void salarycalc(){
            System.out.println("FullTime");
        }
    }

class PartTime extends EmployeeSalary{
    int hourworked;
    double hourlypay;
    public PartTime(int hourworked,double hourlypay){
        this.hourlypay=hourlypay;
        this.hourworked=hourworked;}
        @Override
        void salarycalc(){
            salary=hourlypay*hourworked;
            System.out.println("PartTime");
        }
        
    }

class Freelancer extends EmployeeSalary{
    int project;
    double payof1project;
    public Freelancer(int project,double payof1project){
        this.project=project;
        this.payof1project=payof1project;
    }
    @Override
    void salarycalc(){
        salary=payof1project*project;
        System.out.println("Freelancer");
    }
}
public class AbstractEmployeeSalary {
    public static void main(String[] args) {
        EmployeeSalary es;

        es=new FullTime(50000.55);
        es.salarycalc();
        es.displaysalary();

        es=new PartTime(4, 800.45);
        es.salarycalc();
        es.displaysalary();

        es=new Freelancer(2, 3000.67);
        es.salarycalc();
        es.displaysalary();
    }
}
