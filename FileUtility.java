import java.io.*;
import java.util.Scanner;
public class FileUtility {
    static final String FILE_PATH = "example.txt";
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("==== File Handling Utility ====");
        System.out.println("1. Write to file");
        System.out.println("2. Read file");
        System.out.println("3. Modify file (Replace word)");
        System.out.print("Choose an option (1/2/3): ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1:
                System.out.print("Enter text to write into the file: ");
                String content = scanner.nextLine();
                writeToFile(content);
                break;
            case 2:
                readFromFile();
                break;
            case 3:
                System.out.print("Enter word to replace: ");
                String oldWord = scanner.nextLine();
                System.out.print("Enter new word: ");
                String newWord = scanner.nextLine();
                modifyFile(oldWord, newWord);
                break;
            default:
                System.out.println("Invalid choice.");
        }
        scanner.close();
    }
    public static void writeToFile(String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write(content);
            System.out.println("File written successfully!");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
    public static void readFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            System.out.println("\n=== File Content ===");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("====================");
        } catch (FileNotFoundException e) {
            System.out.println("File not found. Please write something first.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
    public static void modifyFile(String oldWord, String newWord) {
        File file = new File(FILE_PATH);
        StringBuilder modifiedContent = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                modifiedContent.append(line.replaceAll(oldWord, newWord)).append(System.lineSeparator());
            }
        } catch (IOException e) {
            System.out.println("Error reading file during modification: " + e.getMessage());
            return;
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(modifiedContent.toString());
            System.out.println("File modified successfully!");
        } catch (IOException e) {
            System.out.println("Error writing modified content: " + e.getMessage());
        }
    }
}
