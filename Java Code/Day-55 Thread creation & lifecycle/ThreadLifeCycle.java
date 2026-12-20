public class ThreadLifeCycle {
    public static void main(String[] args) {
        //Thread creation Stage--->
            Thread t1 = new Thread(( ) -> {
                System.out.println("Name of current thread is " + Thread.currentThread().getName());
            });
                System.out.println(t1.getState()); //ans--> New state, this method gives the current stage/state of thread.
        // Runnable state--->
                t1.start();
                System.out.println(t1.getState());//ans--> RUNNABLE state.
        // Terminated State--->
            try{
                Thread.sleep(2000);
            }
            catch(Exception e) {}
            System.out.println(t1.getState()); // TERMINATED STATE
    }
}
