interface MyTaskNB {
    void run();
}
//SINGLE-LINE LAMBDA

public class LambdaWithoutBraces  {
    public static void main(String[] args) {
        MyTaskNB task = () -> System.out.println("Task running - lambda without braces");

        task.run();
    }
}
