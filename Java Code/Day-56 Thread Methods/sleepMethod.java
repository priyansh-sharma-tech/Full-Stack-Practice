
public class sleepMethod {
    public static void main(String[] args) {
                                //Thread Important Methods-->
        //Thread.sleep(milliseconds)--> TIMED-WAITING
            System.out.println("Main Thread Starts");
            try{
                Thread.sleep(2000);// here it goes to TIMED WAITING STAGE for 2seconds.
            }
            catch(InterruptedException e){}
            System.out.println("Main Thread Ends");
    }
}
