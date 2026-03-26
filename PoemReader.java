/**
 * @author Grayson Abel
 */

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class PoemReader {
    public static void main(String[] args) {

        try {
            // Open the file for reading
            File file = new File("poem2.txt");
            Scanner input = new Scanner(file);

            // Read pairs of lines: poem name then poet
            while (input.hasNextLine()) {
                String poemName = input.nextLine();
                String poetName = input.nextLine();

                // Create Poem object
                Poem poem = new Poem();
                poem.setName(poemName);
                poem.setPoet(poetName);

                // Print poem info to console
                System.out.println(poem);
            }

            input.close();

        } catch (IOException e) {
            System.out.println("Error reading the file.");
        }
    }
}