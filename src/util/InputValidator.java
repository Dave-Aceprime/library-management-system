package util;

import java.util.Scanner;

/**
 * Centralizes input reading + validation so Main.java doesn't end up
 * full of repetitive try/catch and re-prompt loops. Every method here
 * keeps asking until it gets valid input — the caller never has to
 * handle a bad value itself.
 */
public class InputValidator {

    private final Scanner scanner;

    public InputValidator(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Reads a non-empty line of text, re-prompting if the user just
     * hits ENTER with nothing typed.
     */
    public String readNonEmptyString(String prompt) {
        String input;
        do {
            ConsoleUI.prompt(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                ConsoleUI.printError("This field cannot be empty. Please try again.");
            }
        } while (input.isEmpty());
        return input;
    }

    /**
     * Reads an integer within [min, max] inclusive, re-prompting on
     * anything that isn't a valid number or is out of range.
     */
    public int readIntInRange(String prompt, int min, int max) {
        while (true) {
            ConsoleUI.prompt(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value < min || value > max) {
                    ConsoleUI.printError("Please enter a number between " + min + " and " + max + ".");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                ConsoleUI.printError("That's not a valid number. Please try again.");
            }
        }
    }

    /**
     * Very basic ISBN format check — just enforces non-empty and a
     * reasonable length. Real ISBN checksum validation is out of
     * scope for this project; documented here so it's an explicit
     * design choice, not an oversight.
     */
    public boolean isValidIsbn(String isbn) {
        return isbn != null && isbn.trim().length() >= 5;
    }
}
