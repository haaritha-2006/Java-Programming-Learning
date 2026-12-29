interface MyTaskf{
    void run();
}

public class funcInterface {
    public static void main(String[] args) {
        MyTaskf task = new MyTaskf() {
            public void run() {
                System.out.println("Task running - normal way");
            }
        };

        task.run();
    }
}
