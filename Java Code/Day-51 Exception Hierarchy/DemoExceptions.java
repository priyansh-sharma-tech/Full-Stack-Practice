public class DemoExceptions {
    public static void main(String[] args) {
        try{
            System.out.println(4/0); // new ArithmeticException(/ by zero);
        }
        // we can make catch of the above block byy all the parent hierrerchy.
        // Also we can call sibling classes in single parameter by using or(|) symbol.
        catch(ArithmeticException | NullPointerException | IndexOutOfBoundsException e ){
            System.out.println(e.getMessage());
        }
        catch(RuntimeException e ){
            System.out.println(e.getMessage());
        }
        catch(Exception e ){
            System.out.println(e.getMessage());
        }
        // but Throwable is not recommended bcoz throwable is also extended by error, & it may catch errors.
        catch(Throwable e ){ 
            System.out.println(e.getMessage());
        }
    }
}
