class withoutSync extends Thread {

    static int x = 0;

    public void run() {
        for(int i = 0; i < 100; i++) {
            x = x + 1;
        }
    }

    public static void main(String[] args) throws Exception {
        withoutSync t1 = new withoutSync();
        withoutSync t2 = new withoutSync();

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(x);
    }
}
