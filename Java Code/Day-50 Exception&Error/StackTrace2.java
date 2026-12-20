public class StackTrace2 {
    public static void main(String[] args) {
        // Here we are going to handle the exception of the {StackTrace.java} file.
        int a = 5;
        int b = 0;
            methodA(a,b);
        System.out.println("next step is printing on console.");
    }
     private static void methodA(int a, int b){
        methodB(a,b);
    }
    private static void methodB(int a, int b){
       try{
        System.out.println(a/b); // illegal --> new ArithmeticException("/by zero")
       }
       catch(ArithmeticException e){
        System.out.println("Division by 0 is not allowed");
       }
    // note me try & catch ko kisi bhi method me rakh skta hu
    // kuki stackTrace Step wise check krta ha to result same hi aayga.
    }
}
