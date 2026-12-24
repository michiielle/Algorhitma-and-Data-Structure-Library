package algodat.queue;

import algodat.stack.LinkedStack;
import algodat.stack.Stack;

/**
 * Checks whether a string is a palindrome (ignoring spaces and letter casing)
 * by comparing LIFO ({@link LinkedStack}) and FIFO ({@link LinkedQueue}) output.
 * Preserved from the original repository.
 */
public class PalindromeChecker {

    private PalindromeChecker() {
    }

    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }
        Stack stack = new LinkedStack();
        Queue queue = new LinkedQueue();

        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c != ' ') {
                char lower = Character.toLowerCase(c);
                stack.push(lower);
                queue.enqueue(lower);
                count++;
            }
        }

        for (int j = 0; j < count; j++) {
            if (stack.pop() != queue.dequeue()) {
                return false;
            }
        }
        return true;
    }
}
