import java.util.Stack;

public class RPNEvaluator {
    public static int evaluateRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        for (String token : tokens) {
            // Jika token adalah operator
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int b = stack.pop(); // Operand kedua
                int a = stack.pop(); // Operand pertama

                switch (token) {
                    case "+": stack.push(a + b); break;
                    case "-": stack.push(a - b); break;
                    case "*": stack.push(a * b); break;
                    case "/": stack.push(a / b); break; // Java otomatis truncate ke nol
                }
            } else {
                // Jika token adalah angka, masukkan ke stack
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        // Contoh Test Case
        String[] tokens = {"2", "1", "+", "3", "*"};
        System.out.println("Output RPN: " + evaluateRPN(tokens)); // Hasil: 9
    }
}