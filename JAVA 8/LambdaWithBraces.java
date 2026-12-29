interface MyTaskB {
    void run();
}
//braces for multiple statements inside method 
public class LambdaWithBraces {
    public static void main(String[] args) {
        MyTaskB task = () -> {
            System.out.println("Task started");//stmt 1
            System.out.println("Task running");//stmt 2
        };

        task.run();
    }
}
