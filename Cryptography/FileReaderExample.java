//Step 1: Import the correct libraries
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileReaderExample {
     public static void main(String[] args) {
        // Step 2: Use a try-catch block
        try {
            
            // Step 3: Create File and Scanner objects
            File nameFile = new File("names.txt");
            Scanner reader = new Scanner(nameFile);
            System.out.println("Reading names from file...");
            
            // Step 4: Loop through the file and close
            while (reader.hasNextLine()) { // Checks if there is more to read
                String name = reader.nextLine(); // Reads the entire next line
                System.out.println(name);
            }
            reader.close(); // Important: close the scanner

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
            e.printStackTrace(); // Prints detailed error info
        }
    }
}
