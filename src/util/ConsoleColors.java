package util;

/**
 * ANSI escape codes for colored/styled console output.
 * Works natively in VS Code's integrated terminal, Linux, and macOS.
 * On Windows cmd.exe, call ConsoleUI.enableAnsiOnWindows() once at the
 * start of main() — VS Code's terminal does NOT need this.
 */
public class ConsoleColors {

    // Reset
    public static final String RESET = "\u001B[0m";

    // Regular colors
    public static final String BLACK  = "\u001B[30m";
    public static final String RED    = "\u001B[31m";
    public static final String GREEN  = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE   = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN   = "\u001B[36m";
    public static final String WHITE  = "\u001B[37m";

    // Bold variants
    public static final String BOLD        = "\u001B[1m";
    public static final String BOLD_RED    = "\u001B[1;31m";
    public static final String BOLD_GREEN  = "\u001B[1;32m";
    public static final String BOLD_YELLOW = "\u001B[1;33m";
    public static final String BOLD_CYAN   = "\u001B[1;36m";

    private ConsoleColors() {
        // utility class, no instances
    }
}
