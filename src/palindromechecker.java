public class palindromechecker {
    public static void main(String[] args) {

        String word = "level";   // Input string
        String reversed = "";    // To store reversed string

        // Reverse string using for loop
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }

        // Compare original and reversed string
        if (word.equals(reversed)) {
            System.out.println(word + " is a Palindrome.");
        } else {
            System.out.println(word + " is NOT a Palindrome.");
        }
    }
}
