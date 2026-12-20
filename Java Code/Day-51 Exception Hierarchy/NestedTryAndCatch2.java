public class NestedTryAndCatch2 {
    public static void main(String[] args) {
        //CASE-2 ===>>>> Outer Catch will handle Inner exception
         try{
            System.out.println("Outer try Starts");
                try{
                    System.out.println("Innner try Starts");
                    System.out.println(5/0);
                    System.out.println("Inner try ends");
                }

                catch(NullPointerException e){
                    System.out.println("Nulls are not allowed");
                }
            System.out.println("Outer try ends");
        }
        catch(ArithmeticException e ){
            System.out.println("Divide by 0 is not alloued : Outer");
        }
    }
}
//Result -->
/*
Outer try Starts
Inner try Starts
Divide by 0 is not allowed : Outer
*/
