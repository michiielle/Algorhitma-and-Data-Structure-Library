package algodat.stack;

/**
 * Utility class providing balanced bracket validation, infix-to-postfix conversion
 * (Shunting-yard), and postfix expression evaluation backed by {@link LinkedStack}.
 */
public class InfixToPostfix {

    private InfixToPostfix() {
    }

    private static int precedence(char op) {
        return switch (op) {
            case '^' -> 3;
            case '*', '/' -> 2;
            case '+', '-' -> 1;
            default -> 0;
        };
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    /**
     * Checks whether {@code ()}, {@code {}}, and {@code []} brackets are properly balanced.
     */
    public static boolean isBalancedParentheses(String expr) {
        if (expr == null) {
            return false;
        }
        Stack st = new LinkedStack();
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == '(' || c == '{' || c == '[') {
                st.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (st.isEmpty()) {
                    return false;
                }
                int topChar = st.pop();
                if ((c == ')' && topChar != '(')
                        || (c == '}' && topChar != '{')
                        || (c == ']' && topChar != '[')) {
                    return false;
                }
            }
        }
        return st.isEmpty();
    }

    /**
     * Converts an infix arithmetic expression (multi-digit integers, {@code + - * / ^}, parentheses)
     * into space-separated postfix (Reverse Polish Notation).
     */
    public static String convert(String expr) {
        if (expr == null) {
            return "";
        }
        if (!isBalancedParentheses(expr)) {
            throw new IllegalArgumentException("Unbalanced parentheses in expression: " + expr);
        }
        Stack ops = new LinkedStack();
        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < expr.length()) {
            char c = expr.charAt(i);
            if (c == ' ' || c == '\t') {
                i++;
                continue;
            }
            if (c >= '0' && c <= '9') {
                while (i < expr.length() && expr.charAt(i) >= '0' && expr.charAt(i) <= '9') {
                    out.append(expr.charAt(i));
                    i++;
                }
                out.append(' ');
                continue;
            }
            if (c == '(') {
                ops.push(c);
            } else if (c == ')') {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    out.append((char) ops.pop()).append(' ');
                }
                if (!ops.isEmpty() && ops.peek() == '(') {
                    ops.pop();
                }
            } else if (isOperator(c)) {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    char topOp = (char) ops.peek();
                    int pTop = precedence(topOp);
                    int pCur = precedence(c);
                    boolean shouldPop = (c == '^') ? (pTop > pCur) : (pTop >= pCur);
                    if (!shouldPop) {
                        break;
                    }
                    out.append((char) ops.pop()).append(' ');
                }
                ops.push(c);
            }
            i++;
        }
        while (!ops.isEmpty()) {
            int op = ops.pop();
            if (op != '(') {
                out.append((char) op).append(' ');
            }
        }
        return out.toString().trim();
    }

    /**
     * Evaluates a space-separated postfix expression containing non-negative integers and operators.
     */
    public static int evaluatePostfix(String expr) {
        if (expr == null || expr.trim().isEmpty()) {
            return 0;
        }
        Stack st = new LinkedStack();
        int i = 0;
        while (i < expr.length()) {
            char c = expr.charAt(i);
            if (c == ' ' || c == '\t') {
                i++;
                continue;
            }
            if (c >= '0' && c <= '9') {
                int num = 0;
                while (i < expr.length() && expr.charAt(i) >= '0' && expr.charAt(i) <= '9') {
                    num = num * 10 + (expr.charAt(i) - '0');
                    i++;
                }
                st.push(num);
                continue;
            }
            if (isOperator(c)) {
                int b = st.pop();
                int a = st.pop();
                int res = switch (c) {
                    case '+' -> a + b;
                    case '-' -> a - b;
                    case '*' -> a * b;
                    case '/' -> {
                        if (b == 0) {
                            throw new ArithmeticException("Division by zero in postfix expression: " + expr);
                        }
                        yield a / b;
                    }
                    case '^' -> (int) Math.pow(a, b);
                    default -> 0;
                };
                st.push(res);
            }
            i++;
        }
        return st.isEmpty() ? 0 : st.pop();
    }
}
