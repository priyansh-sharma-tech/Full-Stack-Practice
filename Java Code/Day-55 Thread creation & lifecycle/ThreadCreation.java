
public class ThreadCreation {
    public static void main(String[] args) {
        //Threads
        MyThread t1 = new MyThread();
        t1.start();// this method comes from thread class.
    }
}
//Thread class extend---->
class MyThread extends Thread {
    @Override
    public void run() { // this method comes from Runnable interface.
        System.out.println("Thread is Running");
    }
}
/*
Behind the Scenes--->
t1.start(); --> JVM asks OS (Operating System) to create a new thread.
Thread gets own Stack/PC space.
now, thread execute Run method()
*/
