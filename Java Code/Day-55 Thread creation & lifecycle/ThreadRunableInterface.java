public class ThreadRunableInterface {
    public static void main(String[] args) {
        //MyRunnable r1 = new MyRunnable();
        //Thread t1= new Thread(r1); // creating a new thread.
            //t1.start(); // this method comes from Thread class.

        // By using LAMBDA--->
        Thread t2 = new Thread(() -> System.out.println("Thread is running in LAMBDA Runnable"));
            t2.start();
    }
}
// Thread using Runable Interface-->
// class MyRunnable implements Runnable{
//     @Override
//     public void run() { // this method comes from runable interface.
//         System.out.println("Thread is Running in Runnable");
//     }
//}