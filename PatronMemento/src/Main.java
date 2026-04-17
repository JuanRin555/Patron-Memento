
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        History history = new History();
        Scanner scanner = new Scanner(System.in);
        int option;

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   Memento Pattern — Text Editor      ║");
        System.out.println("╚══════════════════════════════════════╝");

        do {
            printMenu();
            System.out.print("Select an option: ");

            while (!scanner.hasNextInt()) {
                System.out.println("[!] Invalid input. Please enter a number between 1 and 5.");
                scanner.next();
            }
            option = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (option) {
                case 1 -> {
                    System.out.print("[>] Enter new text: ");
                    String text = scanner.nextLine();
                    editor.write(text);
                    System.out.println("[OK] Text updated.");
                }
                case 2 -> {
                    history.push(editor.save());
                    System.out.println("[OK] State saved. Checkpoints available: " + history.size());
                }
                case 3 -> {
                    if (!history.hasHistory()) {
                        System.out.println("[!] No saved states to undo.");
                    } else {
                        TextMemento last = history.pop();
                        editor.restore(last);
                        System.out.println("[OK] Undo applied. Checkpoints remaining: " + history.size());
                    }
                }
                case 4 -> {
                    String content = editor.getContent();
                    if (content.isEmpty()) {
                        System.out.println("[i] The editor is currently empty.");
                    } else {
                        System.out.println("[i] Current text: \"" + content + "\"");
                    }
                }
                case 5 -> System.out.println("[>] Exiting editor. Goodbye!");
                default -> System.out.println("[!] Invalid option. Choose between 1 and 5.");
            }

            System.out.println();

        } while (option != 5);

        scanner.close();
    }

    /**
     * Prints the main menu options to the console.
     */
    private static void printMenu() {
        System.out.println("┌──────────────────────────────────┐");
        System.out.println("│  1. Write / update text           │");
        System.out.println("│  2. Save current state            │");
        System.out.println("│  3. Undo last saved state         │");
        System.out.println("│  4. Show current text             │");
        System.out.println("│  5. Exit                          │");
        System.out.println("└──────────────────────────────────┘");
    }
}
