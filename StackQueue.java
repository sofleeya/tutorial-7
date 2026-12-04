import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/**
 * Tutorial 7 - Q10: Stack & Queue
 * For each test case:
 *   letter   -> push onto the stack
 *   asterisk -> if the stack is not empty, pop it and enqueue the letter into the queue
 * Output the content of the stack (top first) followed by the content of the queue (front first).
 */
public class StackQueue {

    // Build the text "[ a b c ]" (or "[ ]" if there are no items)
    private static String show(Iterable<Character> items) {
        StringBuilder sb = new StringBuilder("[");
        for (char c : items) {
            sb.append(' ').append(c);
        }
        sb.append(" ]");
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < t && sc.hasNextLine(); i++) {
            String line = sc.nextLine();

            Deque<Character> stack = new ArrayDeque<>(); // push/pop work at the top (head)
            Queue<Character> queue = new LinkedList<>();  // add at the rear, remove from the front

            for (char ch : line.toCharArray()) {
                if (Character.isLetter(ch)) {
                    stack.push(ch);
                } else if (ch == '*') {
                    if (!stack.isEmpty()) {
                        queue.add(stack.pop());
                    }
                }
            }

            // ArrayDeque iterates from the top of the stack, LinkedList from the front of the queue
            System.out.println(show(stack) + " " + show(queue));
        }
        sc.close();
    }
}
