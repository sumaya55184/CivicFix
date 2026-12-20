import java.util.Scanner;

/** Reads console input. nextLine() throws NoSuchElementException when input ends. */
public class InputHelper {
    private final Scanner in = new Scanner(System.in);

    public String ask(String label) {
        System.out.print(label + ": ");
        return in.nextLine().trim();
    }

    public int askInt(String label) {
        while (true) {
            try {
                return Integer.parseInt(ask(label));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
