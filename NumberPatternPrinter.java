import java.util.Scanner;

public class NumberPatternPrinter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== NUMBER PATTERN PRINTER ===");
        System.out.print("Enter your NIM: ");
        String nim = input.nextLine();
        
        // Get last 2 digits of NIM
        int n;
        if (nim.length() >= 2) {
            String lastTwoDigits = nim.substring(nim.length() - 2);
            n = Integer.parseInt(lastTwoDigits);
        } else {
            System.out.println("NIM is too short!");
            return;
        }
        
        // Check if n < 10, then add 10
        if (n < 10) {
            n += 10;
        }
        
        System.out.println("n = " + n);
        System.out.print("Output: ");
        
        // Print the series
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0) {
                System.out.print("#");
            } else if (i % 2 == 0) {
                System.out.print(i);
            } else {
                System.out.print("*");
            }
        }
        System.out.println();
    }
}