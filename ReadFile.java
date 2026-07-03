import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {

    public static void readData() {

        try (BufferedReader br =
                new BufferedReader(new FileReader("data.txt"))) {

            String line = br.readLine();
            System.out.println(line);

        } catch (IOException e) {

            System.out.println("Error reading file.");
        }
    }
}