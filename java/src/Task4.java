import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Task4 {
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
        outputFile = new PrintWriter(new FileWriter("results/java/task4.txt"));

        Runnable savedFunction = outerFunction();
        savedFunction.run();
        savedFunction.run();

        outputFile.close();
    }
}
