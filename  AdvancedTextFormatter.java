import java.util.*;

class AdvancedTextFormatter {
    public static void main(String[] args) {

        String fullName = " john WICK ";
        String email = "john.wick@example.com";
        String sentence = "Hello Java World";

        // 1. Convert full name to Title Case
        String[] names = fullName.trim().toLowerCase().split("\\s+");
        StringBuilder titleName = new StringBuilder();

        for (String name : names) {
            titleName.append(Character.toUpperCase(name.charAt(0)))
                     .append(name.substring(1))
                     .append(" ");
        }

        System.out.println("Title Case : " + titleName.toString().trim());

        // 2. Mask email
        int at = email.indexOf('@');
        String username = email.substring(0, at);
        String domain = email.substring(at);

        String maskedEmail;

        if (username.length() > 3) {
            maskedEmail = username.substring(0, 3)
                    + "*".repeat(username.length() - 3)
                    + domain;
        } else {
            maskedEmail = username + domain;
        }

        System.out.println("Masked Email : " + maskedEmail);

        // 3. Validate email using regex
        boolean validEmail = email.matches(
                "[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");

        System.out.println("Email Valid : " + validEmail);

        // 4. Reverse each word individually
        String[] words = sentence.split("\\s+");
        StringBuilder reversed = new StringBuilder();

        for (String word : words) {
            reversed.append(new StringBuilder(word).reverse()).append(" ");
        }

        System.out.println("Reversed Words : " + reversed.toString().trim());

        // 5. Count vowels
        int vowels = 0;

        for (char ch : sentence.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(ch) != -1) {
                vowels++;
            }
        }

        System.out.println("Vowel Count : " + vowels);

        // 6. == vs equals()
        String s1 = new String("Java");
        String s2 = new String("Java");

        System.out.println("Using == : " + (s1 == s2));
        System.out.println("Using equals() : " + s1.equals(s2));
    }
}