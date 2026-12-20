

import java.util.Scanner;
public class ScannerClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);// new scanner object with parameter of Keyboard input.
        int age = sc.nextInt(); // methods of scanner.
        double num = sc.nextDouble();
        String name = sc.next();
        String college = sc.nextLine();
    }
}
