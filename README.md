# 📘 Java File Handling

This repository demonstrates how to **read and write files in Java** using `FileWriter`, `FileReader`, and `BufferedReader`.
It provides a simple yet effective example of text file operations — writing notes to a file and reading them back line by line.

---

## 🚀 Features

* ✍️ Write text data to a file using `FileWriter`
* 📖 Read data from a file using `BufferedReader`
* 🔄 Automatically handle file creation if it doesn’t exist
* 💡 Clean and beginner-friendly Java implementation

---

## 🧠 Concepts Covered

* Java I/O Streams (`java.io` package)
* File handling with exception management
* Try-with-resources block for automatic resource closing
* Character stream operations

---

## 🧩 Example Program

### 📄 `NotesFileExample.java`

```java
import java.io.*;

public class NotesFileExample {
    public static void main(String[] args) {
        String fileName = "notes.txt";

        // Writing to file
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("Java File Handling Example\n");
            writer.write("1. Writing using FileWriter\n");
            writer.write("2. Reading using BufferedReader\n");
            System.out.println("Notes written successfully to " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        // Reading from file
        System.out.println("\nReading notes from file:");
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
}
```

---

## 🛠️ How to Run the Program

1. **Clone this repository**

   ```bash
   git clone https://github.com/MounikaT22/Java-FileHandling.git
   cd Java-FileHandling
   ```

2. **Compile the Java program**

   ```bash
   javac NotesFileExample.java
   ```

3. **Run the program**

   ```bash
   java NotesFileExample
   ```

4. ✅ A file named `notes.txt` will be created in the same directory, and its contents will be displayed on the console.

---

## 📂 Output Example

```
Notes written successfully to notes.txt

Reading notes from file:
Java File Handling Example
1. Writing using FileWriter
2. Reading using BufferedReader
```

---

## 🧾 Author

**Mounika T**
💼 Aspiring Java Developer | Passionate about Backend Development and File I/O Operations
🔗 [GitHub Profile](https://github.com/MounikaT22)

---

## ⭐ Contribute

If you’d like to improve or extend this example (e.g., appending text, handling user input, or reading large files),
feel free to fork this repo and submit a pull request!

---

### 🏁 License

This project is open-source and available under the [MIT License](LICENSE).
