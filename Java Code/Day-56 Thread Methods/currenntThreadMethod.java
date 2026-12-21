public class currenntThreadMethod {
    public static void main(String[] args) {
        Thread t1 = new Thread(()->{
        System.out.println(Thread.currentThread().getName());
    });
    //t1.setName("Worker-1");// this is to set or change the name of the thread.
    t1.start();
    t1.setName("ttttt");
    }
}
