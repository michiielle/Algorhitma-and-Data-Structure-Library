package algodat.demo;

import algodat.stack.ArrayStack;
import algodat.stack.InfixToPostfix;
import algodat.stack.LinkedStack;
import algodat.stack.Stack;

public class StackDemo {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("DEMO: STACK MODULE");
        System.out.println("========================================");

        System.out.println("\n--- 1. ArrayStack (implements Stack) ---");
        ArrayStack arrayStack = new ArrayStack(4);
        arrayStack.push(10);
        arrayStack.push(20);
        arrayStack.push(30);
        arrayStack.printStack();
        System.out.println("peek=" + arrayStack.peek() + ", search(20)=" + arrayStack.search(20));
        arrayStack.push(40);
        System.out.println("isFull=" + arrayStack.isFull() + ", capacity=" + arrayStack.getCapacity());
        try {
            arrayStack.push(50);
            throw new AssertionError("Expected stack overflow!");
        } catch (IllegalStateException ex) {
            System.out.println("Overflow guard OK: " + ex.getMessage());
        }
        System.out.println("pop=" + arrayStack.pop() + ", pop=" + arrayStack.pop());
        arrayStack.push(100);
        arrayStack.printStack();
        arrayStack.clear();
        System.out.println("After clear -> isEmpty=" + arrayStack.isEmpty());

        System.out.println("\n--- 2. LinkedStack (composes SinglyLinkedList) ---");
        Stack linkedStack = new LinkedStack();
        linkedStack.push(5);
        linkedStack.push(15);
        linkedStack.push(25);
        linkedStack.push(35);
        linkedStack.printStack();
        System.out.println("peek=" + linkedStack.peek() + ", search(15)=" + linkedStack.search(15)
                + ", search(99)=" + linkedStack.search(99));
        System.out.println("pop=" + linkedStack.pop() + ", pop=" + linkedStack.pop());
        linkedStack.printStack();
        linkedStack.clear();
        System.out.println("After clear -> isEmpty=" + linkedStack.isEmpty());

        System.out.println("\n--- 3. InfixToPostfix & Bracket Validation ---");
        String balanced = "{x+(y-[a+b])}";
        String unbalanced = "{x+(y-[a+b)}";
        System.out.println("Balanced " + balanced + " -> " + InfixToPostfix.isBalancedParentheses(balanced));
        System.out.println("Balanced " + unbalanced + " -> " + InfixToPostfix.isBalancedParentheses(unbalanced));

        String infix = "6 - (2 + 3) * 3";
        String postfix = InfixToPostfix.convert(infix);
        int eval = InfixToPostfix.evaluatePostfix(postfix);
        System.out.println("Infix   : " + infix);
        System.out.println("Postfix : " + postfix);
        System.out.println("Eval    : " + eval);
        if (eval != -9) {
            throw new AssertionError("Expected -9, got " + eval);
        }

        String slideExpr = "6 2 3 + - 3 8 2 / + *";
        int slideVal = InfixToPostfix.evaluatePostfix(slideExpr);
        System.out.println("Slide postfix (" + slideExpr + ") = " + slideVal);
        if (slideVal != 7) {
            throw new AssertionError("Expected 7, got " + slideVal);
        }

        String powerExpr = "2 ^ 3 ^ 2";
        String powerPost = InfixToPostfix.convert(powerExpr);
        int powerVal = InfixToPostfix.evaluatePostfix(powerPost);
        System.out.println("Right-assoc power: " + powerExpr + " -> " + powerPost + " = " + powerVal);
        if (powerVal != 512) {
            throw new AssertionError("Expected 512 for 2^(3^2), got " + powerVal);
        }
    }
}
