/**
 * @author Grayson Abel
 */
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


public class Exercise_1 {
    public static void main(String[] args) {
        double sum = 0;
        double lowest = Double.POSITIVE_INFINITY;
        double highest = Double.NEGATIVE_INFINITY;
        int count = 0;

        try {
            // Open the file
            File file = new File("Book1.csv");
            Scanner input = new Scanner (file);

            // Read numbers
            input.useDelimiter(",|\\r?\\n");

            while (input.hasNextDouble()) {
                double number = input.nextDouble();
                sum += number;

                if (number < lowest) {
                    lowest = number;
                }

                if (number > highest) {
                    highest = number;
                }

                count ++;
            }
            input.close();

            double average = sum / count;

            // Put the results in the stats.txt file
            FileWriter writer = new FileWriter("stats.txt");
            writer.write ("The sum of the numbers is: " + sum + "\n");
            writer.write ("The lowest number is: " + lowest + "\n");
            writer.write("The highest number is: " + highest + "\n");
            writer.write ("The average of the numbers is: " + average + "\n");
            writer.close();

            System.out.println("Statistics written to stats.txt");
        }

        catch (IOException ex) {
            System.out.println("Error reading or writing the file");
            ex.printStackTrace();
        }
    }
}
