//DO NOT USE OBJ REFERENCE ;
//USE CLASS_NAME.VARIABLE_NAME TO ACCESS STATIC 
public class StaticVariableEmployee{
    String name;
    int employeeId;
    double salary;

    static String companyName = "ABC Corp";
    static int numberOfEmployees = 0;

    public StaticVariableEmployee(String name, int employeeId, double salary){
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;   

        numberOfEmployees++;
    }
    public static int count(){
        return numberOfEmployees++;
    }


    public static void main(String[]args){
        System.out.println(StaticVariableEmployee.companyName);
        System.out.println(StaticVariableEmployee.numberOfEmployees);
        StaticVariableEmployee e1 = new StaticVariableEmployee("Haaritha", 101, 50000);
        StaticVariableEmployee e2 = new StaticVariableEmployee("Anirudh", 102, 45000);
        StaticVariableEmployee e3 = new StaticVariableEmployee("Priya", 103, 40000);

        System.out.println(StaticVariableEmployee.numberOfEmployees);

    }
}