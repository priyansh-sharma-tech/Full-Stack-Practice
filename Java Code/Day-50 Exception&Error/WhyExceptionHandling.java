public class WhyExceptionHandling {
    public static void main(String[] args) {
        int a = 5;
        int b = 0;
            System.out.println("Step-1"); // this will print.
            System.out.println(a / b); // ArithmeticException will throw.
            System.out.println("Step-2"); // this will not print.
    }
}
