package util;

import java.util.List;

/**
 * Centralizes all presentation logic for the console interface.
 * Keeps formatting/printing OUT of business logic classes
 * (LibraryService, UserService, etc.) — separation of concerns.
 */
public class ConsoleUI {

    private static final int WIDTH = 40;

    private ConsoleUI() {
        // utility class, no instances
    }

    /**
     * Call once at the very start of main() if you plan to demo
     * on plain Windows cmd.exe instead of VS Code's terminal.
     * VS Code's integrated terminal already supports ANSI codes,
     * so this is only needed for raw cmd.exe / older PowerShell.
     */
    public static void enableAnsiOnWindows() {
        try {
            new ProcessBuilder("cmd", "/c", "echo", "off").inheritIO().start().waitFor();
        } catch (Exception ignored) {
            // If this fails, colors just won't render — app still works fine.
        }
    }

    public static void printHeader(String title) {
        String border = "=".repeat(WIDTH);
        System.out.println(ConsoleColors.BOLD_CYAN + border + ConsoleColors.RESET);
        int padding = Math.max(0, (WIDTH - title.length()) / 2);
        System.out.println(ConsoleColors.BOLD_CYAN
                + " ".repeat(padding) + title.toUpperCase()
                + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BOLD_CYAN + border + ConsoleColors.RESET);
    }

    public static void printMenu(String[] options) {
        for (int i = 0; i < options.length; i++) {
            System.out.println(ConsoleColors.CYAN + " " + (i + 1) + ". "
                    + ConsoleColors.RESET + options[i]);
        }
        System.out.println(ConsoleColors.BOLD_CYAN + "-".repeat(WIDTH) + ConsoleColors.RESET);
    }

    public static void printSuccess(String message) {
        System.out.println(ConsoleColors.BOLD_GREEN + "[OK] " + ConsoleColors.RESET
                + ConsoleColors.GREEN + message + ConsoleColors.RESET);
    }

    public static void printError(String message) {
        System.out.println(ConsoleColors.BOLD_RED + "[ERROR] " + ConsoleColors.RESET
                + ConsoleColors.RED + message + ConsoleColors.RESET);
    }

    public static void printWarning(String message) {
        System.out.println(ConsoleColors.BOLD_YELLOW + "[!] " + ConsoleColors.RESET
                + ConsoleColors.YELLOW + message + ConsoleColors.RESET);
    }

    public static void printInfo(String message) {
        System.out.println(ConsoleColors.BLUE + message + ConsoleColors.RESET);
    }

    public static void prompt(String message) {
        System.out.print(ConsoleColors.CYAN + message + ConsoleColors.RESET + " ");
    }

    /**
     * Prints a simple aligned table for a list of items.
     * formatter converts each item into a single display line
     * (caller decides exactly what fields/columns to show).
     */
    public static <T> void printTable(List<T> items, java.util.function.Function<T, String> formatter) {
        if (items.isEmpty()) {
            printWarning("No records to display.");
            return;
        }
        System.out.println(ConsoleColors.BOLD_CYAN + "-".repeat(WIDTH) + ConsoleColors.RESET);
        for (T item : items) {
            System.out.println(formatter.apply(item));
        }
        System.out.println(ConsoleColors.BOLD_CYAN + "-".repeat(WIDTH) + ConsoleColors.RESET);
    }

    public static void pause(java.util.Scanner scanner) {
        System.out.println(ConsoleColors.PURPLE + "Press ENTER to continue..." + ConsoleColors.RESET);
        scanner.nextLine();
    }
}
