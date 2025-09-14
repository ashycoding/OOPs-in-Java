// -----------------------------
// Example of Exception Handling in Java
// -----------------------------

import java.util.Scanner;

public class ExceptionHandling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Normal execution: risky operation
            System.out.print("Enter a number: ");
            int num = sc.nextInt();           // may throw InputMismatchException
            int result = 10 / num;            // may throw ArithmeticException
            System.out.println("Result is: " + result);
        }
        catch (ArithmeticException e) {
            // Handles division by zero
            System.out.println("⚠️ You can't divide by zero. (Like hitting a pothole but avoiding crash)");
        }
        catch (java.util.InputMismatchException e) {
            // Handles invalid input (like entering text instead of number)
            System.out.println("⚠️ Please enter a valid number. (Like wrong gear input in car)");
        }
        finally {
            // Always runs (cleanup)
            System.out.println("🔒 Program finished. Resources closed. (Like locking the car at the end)");
            sc.close(); // resource cleanup
        }
    }
}
