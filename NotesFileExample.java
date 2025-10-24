import java.io.*;

public class NotesFileExample {
    public static void main(String[] args) {
        String fileName = "notes.txt"; // File name

        // Writing to file using FileWriter
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("Java File Handling Example\n");
            writer.write("1. Writing using FileWriter\n");
            writer.write("2. Reading using BufferedReader\n");
            System.out.println("Notes written successfully to " + fileName);
        } catch (IOException e) {
            System.out.println("An error occurred while writing: " + e.getMessage());
        }

        // Reading from file using BufferedReader
        System.out.println("\nReading notes from file:");
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading: " + e.getMessage());
        }
    }
}
