import java.util.*;

public class palindromechecker {
    public static boolean stackPalindrome(String str) {

        Stack<Character> stack = new Stack<>();

        for (char c : str.toCharArray()) {
            stack.push(c);
        }

        for (char c : str.toCharArray()) {
            if (c != stack.pop()) {
                return false;
            }
        }

        return true;
    }

    // Deque Algorithm
    public static boolean dequePalindrome(String str) {

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : str.toCharArray()) {
            deque.add(c);
        }

        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }

        return true;
    }

    // Two Pointer Algorithm
    public static boolean twoPointerPalindrome(String str) {

        int start = 0;
        int end = str.length() - 1;

        while (start < end) {

            if (str.charAt(start) != str.charAt(end)) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        String normalized = input.replaceAll("\\s+", "").toLowerCase();

        // Stack Performance
        long start1 = System.nanoTime();
        stackPalindrome(normalized);
        long end1 = System.nanoTime();

        // Deque Performance
        long start2 = System.nanoTime();
        dequePalindrome(normalized);
        long end2 = System.nanoTime();

        // Two Pointer Performance
        long start3 = System.nanoTime();
        twoPointerPalindrome(normalized);
        long end3 = System.nanoTime();

        System.out.println("\nPerformance Results:");

        System.out.println("Stack Algorithm Time: " + (end1 - start1) + " ns");
        System.out.println("Deque Algorithm Time: " + (end2 - start2) + " ns");
        System.out.println("Two Pointer Algorithm Time: " + (end3 - start3) + " ns");

        scanner.close();
    }
}













































        .........................................................................................................................................................................................................................................................................................................................................................................