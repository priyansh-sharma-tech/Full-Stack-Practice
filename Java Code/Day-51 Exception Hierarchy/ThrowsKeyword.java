import java.io.FileNotFoundException;
import java.io.FileReader;
public class ThrowsKeyword {
    public static void main(String[] args) throws FileNotFoundException { // ab zimadari JVM ki ha.
        // Checked Exceptions ----> throws.
        // "Throws" keyword says that ki me exception ko throw kr ra hu pr me isko handle/catch nahi kr ra hu.
        // agar main method chahe to isko handle krr skta ha, wrna wo bhi "throws" us kr skta ha, as done above.
            readFile();
    }
    private static void readFile() throws FileNotFoundException{ // ab zimadari us method ki ho jo ise call krega--> main
        FileReader fr = new FileReader("abc.txt");
    }
}
