public class yieldMethod {
    public static void main(String[] args) {
        // Thread.yield();==> it gives priority to any other thread, and gives CPU TIME to other Thread of same priority.
        // OS  can reject this, its only like a suggestion to Operating System.
        // we don't prefer to use this method.
        // kuki isse current Thread kisi bhi state me nahi jati ha, sirf jati ha RUNNABLE state mein.
        Thread t1 = new Thread(()-> {
            for(int i = 1; i <= 10; i++){
                System.out.println("t1:" + i);
                Thread.yield();
            }
        });
            t1.start();
        Thread t2 = new Thread(()-> {
            for(int i=11; i<= 20; i++){
                System.out.println("t2:" + i);
            }
        });
            t2.start();

    }
}
