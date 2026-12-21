public class joinMethod {
    public static void main(String[] args) {
        // join() method.
            System.out.println("Main Thread Starts");
                Thread t1 = new Thread(() -> {
                    try{
                        Thread.sleep(2000);//TIMED-WAITING.
                    }
                    catch(InterruptedException e){}
                    System.out.println("Thread-0 starts");   
                });
                t1.start();
            try{
                // Main Thread goes to WAITING state jab tak (Thread t1) execute na ho jaye, then joins "t1".
                    //t1.join();
                    t1.join(1000); // wait for 1-sec only, TIMED-WAITING.
            }
            catch(InterruptedException e){}
            System.out.println("Main Thread Ends");
    }
}
