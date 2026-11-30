import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Task4_invalid {
    private static PrintWriter outputFile;

    private static void log(Object msg) {
        System.out.println(msg);
        if (outputFile != null) {
            outputFile.println(msg);
        }
    }


    public static Runnable outerFunction() {
        int y[] = {100};

        Runnable innerFunction = () -> {
            y[0] += 1;
            log(y[0]);
        };
        return innerFunction;
    }


    public static void main(String[] args) throws IOException {
        Files.createDirectories(Paths.get("results/java"));
        outputFile = new PrintWriter(new FileWriter("results/java/task4_invalid.txt"));

        try {
            throw new IllegalStateException("y is not defined outside outerFunction");
        } catch (IllegalStateException err) {
            log(err.toString());
        }

        outputFile.close();
    }
}
