import java.util.Scanner;

class StringAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine().trim();

        // 1. Word Count
        String[] words = s.split("\\s+");
        System.out.println("Word Count : " + words.length);

        // 2. First and Last Word using substring()
        int firstSpace = s.indexOf(" ");
        int lastSpace = s.lastIndexOf(" ");

        String firstWord = s.substring(0, firstSpace);
        String lastWord = s.substring(lastSpace + 1);

        System.out.println("First Word : " + firstWord);
        System.out.println("Last Word : " + lastWord);

        // 3. First and Last occurrence of 'J'
        System.out.println("First 'J' index : " + s.indexOf('J'));
        System.out.println("Last 'J' index : " + s.lastIndexOf('J'));

        // 4. Lexicographic comparison
        System.out.println("Comparison (first vs last word) : "
                           + firstWord.compareTo(lastWord));

        // 5. Character array and ASCII value
        char[] arr = s.toCharArray();
        System.out.println("First character : " + String.valueOf(arr[0]));
        System.out.println("ASCII value : " + (int) arr[0]);
    }
}  
    
