import java.io.*;

public class FilterStudents {

    public static void main(String[] args) {
        String sourceFile = "students.csv";
        String newFile = "computer_science_students.csv";

        try (
                BufferedReader reader = new BufferedReader(new FileReader(sourceFile));
                BufferedWriter writer = new BufferedWriter(new FileWriter(newFile))
        ) {
            String line;

            // Read and write the header line to the new file
            String header = reader.readLine();
            if (header != null) {
                writer.write(header);
                writer.newLine(); // Add a newline character
            }

            // Read the rest of the file line by line
            try {
                while ((line = reader.readLine()) != null) {
                    String[] fields = line.split(",");

                    // Ensure the line has enough fields
                    if (fields.length > 2) {

                        String major = fields[3].trim();

                        // Define your matching criteria here (e.g., age is 20)
                        if (major.equals("Computer Science")) {
                            writer.write(line);
                            writer.newLine(); // Write the matched line to the new file
                        }
                    }
                }

                System.out.println("Successfully wrote matching students to " + newFile);

            } catch (IOException e) {
                System.err.println("An I/O error occurred: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}