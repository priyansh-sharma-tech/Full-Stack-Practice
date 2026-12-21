import java.util.concurrent.ThreadLocalRandom;

public class DamonThread {
    public static void main(String[] args) {
        //Daemon Threads---> background running threads are known as Daemon threads.
        // It is special because java had divided threads in only 2 types--->
        // 1) User Threads.
        // 2) Daemon Threads.
        // Real use-case==> Garbage collection works totaly on Daemon thread.
        Thread t2 = new Thread(()-> {
            while(true){
                System.out.println("Running");
            }
        });
        t2.setDaemon(true);// ab ye daemon thread ha to ye background me chlegi or main thread ke sath hi end ho jaygi.
        t2.start();
    }
}
