class withSync extends Thread {

    static int x = 0;

    public void run() {
        synchronized(withSync.class) {   // LOCK
            for(int i = 0; i < 100; i++) {
                x = x + 1;
            }
        }
    }

    public static void main(String[] args) throws Exception {
        withSync t1 = new withSync();
        withSync t2 = new withSync();

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(x);
    }
}
