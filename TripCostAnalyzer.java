/*
Exercise 1 — Trip Cost & Fuel Analyzer (Student Starter with TODOs)
Focus: variables, primitive types, operators, input, if/else, formatted output

Compile/Run:
  javac TripCostAnalyzer_Starter.java
  java TripCostAnalyzer_Starter
*/

import java.util.Scanner;

public class TripCostAnalyzer {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // TODO 1: Create at least one named constant (final)
        final double MIN_POSITIVE = 0.0001; 

        System.out.println("=== Trip Cost & Fuel Analyzer ===");

        // TODO 2: Read inputs (double, double, double, int)
        System.out.print("Distance (miles): ");
        double distance = input.nextDouble();

        System.out.print("Fuel efficiency (mpg): ");
        double mpg = input.nextDouble();

        System.out.print("Gas price per gallon ($): ");
        double pricePerGallon = input.nextDouble();

        System.out.print("Passengers (whole number): ");
        int passengers = input.nextInt();

        // TODO 3: Validate inputs using if/else:
        if (distance <= MIN_POSITIVE || mpg <= MIN_POSITIVE || pricePerGallon < 0 || passengers < 0) {
        	System.out.println("Invalid input. Distance and MPG must be > 0. Price and passengers must be >="
        			+ "0.");
        	input.close();
        	return;
        }

        // TODO 4: Compute gallonsNeeded, totalCost, costPerMile
        double gallonsNeeded = distance / mpg;
        double totalCost = gallonsNeeded * pricePerGallon;
        double costPerMile = totalCost / distance;

        // TODO 5: If passengers > 0, compute costPerPassenger = totalCost / passengers
        double costPerPassenger = 0.0;
       if (passengers > 0) {
    	   costPerPassenger = totalCost / passengers;
       }

        // TODO 6: Print results using printf (2 decimals)
        System.out.println("\n--- Results ---");
        System.out.printf("Gallons needed: %.2f%n", gallonsNeeded);
        System.out.printf("Total fuel cost: $%.2f%n", totalCost);
        System.out.printf("Cost per mile: $%.2f%n", costPerMile);
        
        if (passengers > 0) {
        	System.out.printf("Cost per passenger: $%.2f%n", costPerPassenger);
        }

        // TODO 7: Add comments explaining why you chose your data types and formulas.
        // Distance, MPG, and gas price are stored as doubles because they may include decimals.
        // Passengers is an int because it represents a whole number of people.
        // Gallons needed is calculated using distance / mpg to determine fuel usage.
        // Total cost is gallons needed multiplied by price per gallon.
        // Cost per mile divides total cost by distance to measure efficiency.
        // Cost per passenger is only calculated when passengers > 0 to avoid division by zero.

        input.close();
    }
}