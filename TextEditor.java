import java.io.*;
import java.util.Scanner;

public class TextEditor {
    private static StringBuilder text = new StringBuilder();
    private static String clipboard = "";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n===== Simple Text Editor =====");
            System.out.println("Current Text: \"" + text + "\"");
            System.out.println("Clipboard: \"" + clipboard + "\"");
            System.out.println("1. Type Text");
            System.out.println("2. Copy Entire Text");
            System.out.println("3. Cut Entire Text");
            System.out.println("4. Paste Entire Clipboard");
            System.out.println("5. Delete Entire Text");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter text to type: ");
                    String input = scanner.nextLine();
                    text.append(input);
                }
                case 2 -> {
                    clipboard = text.toString();
                    System.out.println("Copied entire text to clipboard: \"" + clipboard + "\"");
                }
                case 3 -> {
                    clipboard = text.toString();
                    text.setLength(0); 
                    System.out.println("Cut entire text to clipboard: \"" + clipboard + "\"");
                }
                case 4 -> {
                    text.append(clipboard);
                    System.out.println("Pasted clipboard to end of text.");
                }
                case 5 -> {
                    text.setLength(0); 
                    System.out.println("Deleted entire text.");
                }
                case 6 -> {
                    System.out.println("Exiting editor. Final text: \"" + text + "\"");
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }
}
