public class NestedTryAndCatch {
    public static void main(String[] args) {
        // CASE-1 =====>>>> Inner try handle its own exception
        try{
            System.out.println("Outer try Starts");
                try{
                    System.out.println("Innner try Starts");
                    System.out.println(5/0);
                    System.out.println("Inner try ends");
                }

                catch(ArithmeticException e){
                    System.out.println("Divide by 0 is not allowed : Inner");
                }
            System.out.println("Outer try ends");
        }
        catch(ArithmeticException e ){
            System.out.println("Divide by 0 is not alloued : Outer");
        }
    }
}
//Result --->
/*
Outer Try Starts
Inner try starts
Divide by 0 is not allowed : Inner
Outer try ends
*/
