import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Task1 {
    private static PrintWriter outputFile;

    private static void log(Object msg) {
        System.out.println(msg);
        if (outputFile != null) {
            outputFile.println(msg);
        }
    }

    private static boolean fnA() {
        log("fnA() called");
        return false;
    }

    private static boolean fnB() {
        log("fnB() called");
        return true;
    }

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Paths.get("results/java"));
        outputFile = new PrintWriter(new FileWriter("results/java/task1.txt"));

        log("result1 = fnA() && fnB()");
        boolean result1 = fnA() && fnB();
        log("Result of fnA() && fnB(): " + result1);

        log("result2 = fnB() || fnA()");
        boolean result2 = fnB() || fnA();
        log("Result of fnB() || fnA(): " + result2);

        outputFile.close();
    }
}
