public class FinalKeyword {
    public static void main(String[] args) {
        Random r1 = new Random();
            System.out.println(r1.PI);
    }
}
class Random{
    final double PI = 3.14;//use of final

    // I can use "final" and "Static" together.
    static final String COLLEGE_NAME = "IIT Solan";// it makes it constant as well as accessable to all.
}