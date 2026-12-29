import java.util.Scanner;

public class InputValidator {
    private final Scanner scanner;
    public InputValidator(Scanner scanner) { this.scanner = scanner; }
    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try { return Integer.parseInt(value); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid whole number."); }
        }
    }
    public String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }
    public int[] readSortedIds(String label) {
        int n;
        do { n = readInt("Number of members in " + label + ": "); if (n < 0) System.out.println("Count cannot be negative."); } while (n < 0);
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = readInt("Enter ID " + (i + 1) + ": ");
        // Sort input so the two-pointer operations receive ascending arrays.
        for (int i = 1; i < n; i++) { int v = a[i], j = i - 1; while (j >= 0 && a[j] > v) { a[j + 1] = a[j]; j--; } a[j + 1] = v; }
        return a;
    }
}
