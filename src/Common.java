import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Common {
    public static List<String> readFile(String filename) {
        List<String> fileContents = new ArrayList<>();
        File myObj = new File("resources", filename);
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                fileContents.add(data);
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
        }
        return fileContents;
    }
}
