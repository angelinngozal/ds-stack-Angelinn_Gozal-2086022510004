import java.util.Scanner;
import java.util.Stack;

public class BracketChecker {

    public static String is_balanced(String s) {
        Stack<Character> stack = new Stack<>();

        // Lakukan iterasi untuk setiap karakter dalam string
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // Jika kurung buka, masukkan ke stack
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } 
            // Jika kurung tutup
            else if (c == ')' || c == '}' || c == ']') {
                // Jika ada kurung tutup tapi stack kosong, berarti tidak seimbang
                if (stack.isEmpty()) {
                    return "not balanced";
                }

                char top = stack.pop();

                // Cek apakah kurung tutup sesuai dengan pasangan kurung bukanya
                if ((c == ')' && top != '(') ||
                    (c == '}' && top != '{') ||
                    (c == ']' && top != '[')) {
                    return "not balanced";
                }
            }
        }

        // Jika di akhir stack kosong, berarti semua seimbang
        return stack.isEmpty() ? "balanced" : "not balanced";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan urutan kurung: ");
        if (sc.hasNextLine()) {
            String input = sc.nextLine();
            System.out.println("Hasil: " + is_balanced(input));
        }

        
        sc.close();
    }
}