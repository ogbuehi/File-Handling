import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        String fileName = "students.csv";
        String studentNameToFind = "Jane Smith";
        String majorValue = null;

        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))){
            String line;
        while ((line = bufferedReader.readLine()) != null) {
            // Split the line by the comma delimiter
            String[] fields = line.split(",");

            // Check if the name field (index 1) matches our target
            if (fields.length > 1 && fields[1].trim().equals(studentNameToFind)) {
                // Get the major field (index 3)
                if (fields.length > 3) {
                    majorValue = fields[3].trim();
                }
                // Break the loop once the record is found
                break;
            }
        }

            // Print the result
            if (majorValue != null) {
                System.out.println("The major for " + studentNameToFind + " is: " + majorValue);
            } else {
                System.out.println("Student not found.");
            }
        } catch (IOException e) {
            System.err.println("An error occurred while reading the file: " + e.getMessage());
        }
    }
}