public class ThreadPriority {
    public static void main(String[] args) {
        // Priority is just an Indication to OS ki zada priority ko phle run krna, it totaly depends on OS.
        Thread t1 = new Thread(()-> {
            System.out.println("Custom Thread is Running.");
        });
        t1.start();
        t1.setPriority(9);
        System.out.println(t1.getPriority());// default priority = 5
    }
}
/*
Thread Priorities
Max-priority= 10
Min-priority= 1
Norm-priority= 5
*/