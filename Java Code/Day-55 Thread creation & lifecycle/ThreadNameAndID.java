public class ThreadNameAndID {
    public static void main(String[] args) {
        // To print the reference name of main thread on the console-->
        System.out.println(Thread.currentThread().getName());// main thread name.
        System.out.println(Thread.currentThread().getId());// main thread id.

        Thread t1 = new Thread(() -> {
            System.out.println("Name of my Thread is--> " + Thread.currentThread().getName());
            System.out.println("ID of my Thread is --> " + Thread.currentThread().getId());
        });  
            t1.start();
        Thread t2 = new Thread(() -> {
            System.out.println("Name of my 2nd Thread is--> " + Thread.currentThread().getName());
            System.out.println("ID of my 2nd Thread is --> " + Thread.currentThread().getId());
        });  
            t2.start();
    }
}
