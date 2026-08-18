import java.util.Scanner;

public class TextNormalizerandValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        // 1. Remove leading/trailing whitespace
        s = s.trim();

        // 2. Check empty string
        if (s.isEmpty()) {
            System.out.println("EMPTY STRING");
            return;
        }

        // 3. Check reserved word
        if (s.equalsIgnoreCase("admin")) {
            System.out.println("RESERVED WORD");
            return;
        }

        // 4. Replace '_' with a space
        s = s.replace("_", " ");

        // 5. Check starts with "temp" and ends with "user"
        if (s.toLowerCase().startsWith("temp") &&
            s.toLowerCase().endsWith("user")) {
            s += " FLAGGED";
        }

        // 6. Print final result
        System.out.println(s);
    }
}
