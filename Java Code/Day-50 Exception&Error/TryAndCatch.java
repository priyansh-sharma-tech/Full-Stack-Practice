public class TryAndCatch {
    public static void main(String[] args) {
            System.out.println("Step-1");
        try{
            int a = 8;
            int b = 0;
                System.out.println(a/b); // illegal --> new ArithmeticException("/by zero")
        }
        catch(ArithmeticException e){
           System.out.println( e.getMessage());
        }
        // finally { // this always runs.
        //     System.out.println("Heyyy");
        // }
            System.out.println("Step-2");
    }
}
