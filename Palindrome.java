import java.util.Arrays;

public class Palindrome {

    public static void main(String[] args) {

        String str1 = " A man a plan a canal Panama ";
        String str2 = " listen ";
        String str3 = " silent ";

        // 1. Clean str1: remove spaces and punctuation, ignore case
        String cleaned = str1.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Palindrome check
        String reversed = new StringBuilder(cleaned).reverse().toString();
        boolean isPalindrome = cleaned.equals(reversed);

        // 2. Anagram check
        String s2 = str2.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String s3 = str3.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        char[] a = s2.toCharArray();
        char[] b = s3.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        boolean isAnagram = Arrays.equals(a, b);

        // 3. Validate cleaned string using regex
        boolean isAlphanumeric = cleaned.matches("[a-zA-Z0-9]+");

        // 4. Check substring "plan"
        boolean containsPlan = cleaned.contains("plan");

        // 5. Format report using String.format()
        String line1 = String.format("Palindrome Check : \"%s\" -> %s",
                str1.trim(), isPalindrome);

        String line2 = String.format("Anagram Check : \"%s\" and \"%s\" -> %s",
                str2.trim(), str3.trim(), isAnagram);

        String line3 = String.format("Alphanumeric Check : \"%s\" -> %s",
                cleaned, isAlphanumeric);

        String line4 = String.format("Substring \"plan\" Check : -> %s",
                containsPlan);

        // Combine multiple lines using String.join()
        String report = String.join("\n", line1, line2, line3, line4);

        System.out.println(report);

        // 6. String pool demonstration using intern() and hashCode()
        String x = new String("Hello");
        String y = "Hello";

        String z = x.intern();

        System.out.println("\nString Pool Demonstration:");
        System.out.println("x == y       : " + (x == y));
        System.out.println("z == y       : " + (z == y));
        System.out.println("x hashCode   : " + x.hashCode());
        System.out.println("y hashCode   : " + y.hashCode());
        System.out.println("z hashCode   : " + z.hashCode());
    }
}