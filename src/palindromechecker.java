public class palindromechecker {
    public static void main(String[] args) {

        String word = "level";   // Input string

        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        // Enqueue and Push characters
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            queue.offer(ch);  // Enqueue (FIFO)
            stack.push(ch);   // Push (LIFO)
        }

        boolean isPalindrome = true;

        // Compare dequeue and pop results
        while (!queue.isEmpty()) {
            if (queue.poll() != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }

        // Print result
        if (isPalindrome) {
            System.out.println(word + " is a Palindrome.");
        } else {
            System.out.println(word + " is NOT a Palindrome.");
        }
    }
}
