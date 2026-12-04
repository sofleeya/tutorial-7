import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/**
 * Tutorial 7 - Q11: Palindrome Phrase
 * Uses a Stack and a Queue.
 * Only letters and digits are used. Upper and lower case are treated as the same.
 * The stack gives the characters in reverse order, the queue gives them in the
 * original order. If every pair is the same, the phrase is a palindrome.
 */
public class PalindromePhrase {

    public static boolean isPalindrome(String text) {
        Deque<Character> stack = new ArrayDeque<>();
        Queue<Character> queue = new LinkedList<>();

        for (char ch : text.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                char c = Character.toLowerCase(ch);
                stack.push(c);   // last in, first out  -> reversed order
                queue.add(c);    // first in, first out -> original order
            }
        }

        while (!stack.isEmpty()) {
            if (stack.pop() != queue.remove()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < t && sc.hasNextLine(); i++) {
            String line = sc.nextLine();
            System.out.println(isPalindrome(line) ? "Yes" : "No");
        }
        sc.close();
    }
}
