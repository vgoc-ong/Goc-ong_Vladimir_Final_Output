/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package finalsoutput;

import java.util.Scanner;

/**
 *
 * @author vladg
 */
public class Finalsoutput {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

        System.out.println("=== 4-Band & 5-Band Resistor OOP Solver & Simulator ===");
        System.out.print("Enter resistor type (4 or 5 bands): ");
        int bands = input.nextInt();

        System.out.print("Band 1 color: ");
        String b1 = input.next();

        System.out.print("Band 2 color: ");
        String b2 = input.next();

        String b3 = "black"; // Default placeholder for 4-band
        if (bands == 5) {
            System.out.print("Band 3 color: ");
            b3 = input.next();
        }

        System.out.print("Multiplier Band color: ");
        String mult = input.next();

        System.out.print("Tolerance Band color: ");
        String tol = input.next();

        // Create the Resistor object (triggers all validation setters)
        Resistor resistor = new Resistor(bands, b1, b2, b3, mult, tol);

        // Display Summary Specs
        double nominal = resistor.calculateNominalOhms();
        double minOhms = resistor.calculateMinOhms();
        double maxOhms = resistor.calculateMaxOhms();

        System.out.println("\n--- Encapsulated Resistor Specifications ---");
        System.out.printf("Configuration       : %d-Band Resistor%n", resistor.getBandCount());
        System.out.printf("Nominal Resistance  : %.2f Ohms%n", nominal);
        System.out.printf("Tolerance           : ±%.2f%% (±%.2f Ohms)%n",
                resistor.getToleranceDecimal() * 100, resistor.calculateToleranceOhms());
        System.out.printf("Acceptable Range    : %.2f to %.2f Ohms%n", minOhms, maxOhms);

        // Single Measured Check
        System.out.print("\nEnter a single measured resistance (Ohms): ");
        double measured = input.nextDouble();
        String status = resistor.isWithinTolerance(measured) ? "PASS" : "FAIL";
        System.out.printf("Result: %s (Percent Error: %.2f%%)%n",
                status, resistor.calculatePercentError(measured));

        // 6. Parametric Sweep & Formatted Console Table (Loops & Arrays)
        // Sweeps simulated batch test values around nominal (-12% to +12%)
        double[] errorMultipliers = {0.88, 0.92, 0.95, 0.98, 1.00, 1.02, 1.05, 1.08, 1.12};

        System.out.println("\n--- Parametric Sweep: Simulated Quality Control Table ---");
        System.out.println("+------------------+-------------------+---------------+--------+");
        System.out.println("| Test Sample      | Measured (Ohms)   | % Error       | Status |");
        System.out.println("+------------------+-------------------+---------------+--------+");

        for (int i = 0; i < errorMultipliers.length; i++) {
            double testOhms = nominal * errorMultipliers[i];
            double pctError = resistor.calculatePercentError(testOhms);
            String passFail = resistor.isWithinTolerance(testOhms) ? "PASS" : "FAIL";

            System.out.printf("| Sample %-9d | %17.2f | %+12.2f%% | %-6s |%n",
                    (i + 1), testOhms, pctError, passFail);
        }
        System.out.println("+------------------+-------------------+---------------+--------+");

        input.close();
    }
}  