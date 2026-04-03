package Corejavaproject;
import java.util.*;

public class SimpleCalculator {

    // ✅ Use double instead of int
    public static double calculate(double num1, double num2, char operator) {
        double result;

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if (num2 != 0)
                    result = num1 / num2;
                else {
                    System.out.println("Error! Division by zero is not allowed.");
                    return Double.NaN; // Not a Number
                }
                break;

            default:
                System.out.println("Invalid Operator!");
                return Double.NaN;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Simple Calculator ===");
        System.out.print("Enter the first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter the second number: ");
        double num2 = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0); // ✅ Use next() instead of nextLine()

        double result = calculate(num1, num2, operator);
        System.out.println("Result: " + result);

        sc.close();
    }
}
