import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int dividend = 0;
        int divisor = 0;
        
        try {
            // Get first number
            System.out.print("Enter the dividend (numerator): ");
            dividend = scanner.nextInt();
            
            // Get second number
            System.out.print("Enter the divisor (denominator): ");
            divisor = scanner.nextInt();
            
            // Perform division
            int result = dividend / divisor;
            System.out.println("Result: " + dividend + " / " + divisor + " = " + result);
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid integers only!");
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
        } catch (Exception e) {
            System.out.println("Error: An unexpected error occurred - " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Program completed.");
        }
    }
}
