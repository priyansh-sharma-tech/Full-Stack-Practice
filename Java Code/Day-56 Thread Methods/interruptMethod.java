public class interruptMethod {
    public static void main(String[] args) throws InterruptedException{
        // t1.interrupt();
        //sends signal to "t1" thread that it should stop doing what its doing.
        // we can send signal / request only.
        Thread t1 = new Thread(()-> {
            // while (true){ // Infinite loop.......(t1.interrupt();) can't stop the loop.
            //     System.out.println("Running");
            // }
            while(! Thread.currentThread().isInterrupted()){// here is the use of (.interrupt();) 
                System.out.println("Running while not true.");
            }
        });
        t1.start();
        Thread.sleep(2000);// sleeps MAIN thread for 2 seconds & tab tak interrupt(); bhi kaam ni krega.
        t1.interrupt();// only requesting "OS" to stop.
    }
}
