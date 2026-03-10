import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class OperationChastise {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter initial momentum (n): ");
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            calculateBounces(n);
        }
        
    }

    public static void calculateBounces(int n) {
        ArrayList<Integer> bounces = new ArrayList<>();
        int current = n;
        
        // Add the final momentum
        bounces.add(current);
        
        // Calculate backwards: each step is roughly half of the previous
        while (current > 1) {
            current = (int) Math.ceil(current / 2.0);
            bounces.add(current);
        }
        
        // Sort to match output: 1 3 6 12...
        Collections.sort(bounces);
        
        // Print the sequence
        for (int i = 0; i < bounces.size(); i++) {
            System.out.print(bounces.get(i) + (i == bounces.size() - 1 ? "" : " "));
        }
        System.out.println();
    }
}
