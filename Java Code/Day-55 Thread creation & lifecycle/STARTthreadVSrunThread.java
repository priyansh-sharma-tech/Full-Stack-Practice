public class STARTthreadVSrunThread {
    public static void main(String[] args) {
        Thread t1 = new Thread(() ->{
            System.out.println("current thread is--> " + Thread.currentThread().getName());
        });
            t1.start();// ye ander se OS ko ek new thread kko launch krta ha.
            t1.run(); // ye tab tak thread ko run ni krega jab tak thread me .start() method ni chlega.
    }
}
