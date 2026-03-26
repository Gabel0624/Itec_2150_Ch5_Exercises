/**
 * @author Grayson Abel
 */
import java.io.FileWriter;
import java.io.IOException;

public class PoemDemo {
    public static void main(String[] args) {
        // Create Poem objects
        Poem poem1 = new Poem();
        poem1.setName ("The Road Not Taken");
        poem1.setPoet ("Robert Frost");

        Poem poem2 = new Poem();
        poem2.setName ("Still I Rise");
        poem2.setPoet ("Maya Angelou");

        Poem poem3 = new Poem();
        poem3.setName ("Ozymandias");
        poem3.setPoet ("Percy Bysshe Shelley");

        try {
            // Open poems.txt for writing
            FileWriter writer = new FileWriter("poems.txt");

            // Write poem information
            writer.write("Poem 1\n");
            writer.write ("Name: " + poem1.getName() + "\n");
            writer.write ("Writer: " + poem1.getPoet() + "\n");
            writer.write ("\n");

            writer.write("Poem 2\n");
            writer.write ("Name: " + poem2.getName() + "\n");
            writer.write ("Writer: " + poem2.getPoet() + "\n");
            writer.write ("\n");

            writer.write("Poem 3\n");
            writer.write ("Name: " + poem3.getName() + "\n");
            writer.write ("Writer: " + poem3.getPoet() + "\n");
            writer.write ("\n");

            writer.close();

            System.out.println("Poems writen to poems.txt");
        }
        catch (IOException ex) {
            System.out.println("Error writing poems.txt");
            ex.printStackTrace();
        }
    }
}
