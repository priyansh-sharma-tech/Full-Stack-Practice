
public class Synchronized {
    public static void main(String[] args) {
         Counter c1 = new Counter();
        Thread t1 = new Thread(()-> {
            for(int i=1; i<=10000; i++){
                c1.increment();
            }
        });
        Thread t2 = new Thread(()-> {
            for(int i=1; i<=10000; i++){
                c1.increment();
            }
        });
        t1.start();
        t2.start();
            try{// ye main thread ko bol ri ha ki tu abhi ruk or "t1, t2" ko join krr..
                t1.join();
                t2.join();
            }
            catch(InterruptedException e) {}
            System.out.println(c1.count);
    }

}
class Counter {
   public int count = 0;
   synchronized void increment(){ // this method is a "critical section" bcoz, multiple threads are sharing this area, hence this is a risky area.
    count++; //this is the "shared resource" of the critical section.
   }
}
// because synchronized keyword locks the critical section & it allows only one thread at a single time to enter in it.
