package Javaclass;


import java.util.Scanner;

public class ElectricityBillCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Display meter types
        System.out.println("Select meter type:");
        System.out.println("1. 1-Phase");
        System.out.println("2. 2-Phase");
        System.out.println("3. 3-Phase");
        System.out.print("Enter your choice (1/2/3): ");
        int meterType = scanner.nextInt();

        // Get units consumed
        System.out.print("Enter number of units consumed: ");
        int units = scanner.nextInt();

        double ratePerUnit;
        String phaseType;

        // Determine rate and phase type
        switch (meterType) {
            case 1:
                ratePerUnit = 5.0;
                phaseType = "1-Phase";
                break;
            case 2:
                ratePerUnit = 7.0;
                phaseType = "2-Phase";
                break;
            case 3:
                ratePerUnit = 10.0;
                phaseType = "3-Phase";
                break;
            default:
                System.out.println("Invalid meter type selected.");
                return;
        }

        // Calculate bill
        double billAmount = units * ratePerUnit;

        // Output
        System.out.println("\n--- Electricity Bill Details ---");
        System.out.println("Load Type: " + phaseType);
        System.out.println("Units Consumed: " + units);
        System.out.println("Rate per Unit: ₹" + ratePerUnit);
        System.out.println("Total Bill Amount: ₹" + billAmount);
    }
}
