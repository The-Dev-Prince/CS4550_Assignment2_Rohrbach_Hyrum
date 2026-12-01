import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Task3 {
    private static PrintWriter outputFile;

    private static void log(Object msg) {
        System.out.println(msg);
        if (outputFile != null) {
            outputFile.println(msg);
        }
    }

    public static class Box {
        public int value;

        public Box(int value) {
            this.value = value;
        }
    }

    public static void modifyValues(int paramA, Box paramObj) {
        log("Inside modifyValues: paramA = " + paramA + ", paramObj.value = " + paramObj.value);
        paramA = 99;
        paramObj.value = 99;
        paramObj = new Box(500);
        log("Inside modifyValues after modification: paramA = " + paramA + ", paramObj.value = " + paramObj.value);
    }

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Paths.get("results/java"));
        outputFile = new PrintWriter(new FileWriter("results/java/task3.txt"));

        int a = 10;
        Box b = new Box(10);
        log("Before modifyValues: a = " + a + ", b.value = " + b.value);
        modifyValues(a, b);
        log("After modifyValues: a = " + a + ", b.value = " + b.value);
        outputFile.close();
    }
}
