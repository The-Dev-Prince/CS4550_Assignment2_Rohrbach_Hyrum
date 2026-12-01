import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Task2 {
    private static int x = 5;
    private static PrintWriter outputFile;

    private static void log(Object msg) {
        System.out.println(msg);
        if (outputFile != null) {
            outputFile.println(msg);
        }
    }

    public static int readX() {
        return x;
    }

    public static int incrementAndReturn() {
        x += 10;
        return x;
    }

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Paths.get("results/java"));
        outputFile = new PrintWriter(new FileWriter("results/java/task2.txt"));

        x = 5;
        int left = readX();
        int right = incrementAndReturn();
        int total = left + right;
        log("Left: " + left + " Right: " + right + " Total: " + total + " x: " + x);

        x = 5;
        total = readX() + incrementAndReturn();
        log("Total: " + total + " x: " + x);

        outputFile.close();
    }
}
