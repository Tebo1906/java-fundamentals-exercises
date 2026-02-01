/*
Exercise 2 — Paycheck & Overtime Calculator (Student Starter with TODOs)
Focus: variables, primitives, operators, type conversion, branching, formatted output

Compile/Run:
  javac PaycheckOvertime_Starter.java
  java PaycheckOvertime_Starter
*/

import java.util.Scanner;

public class PaycheckOvertime {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // TODO 1: Create named constants:
        final double OVERTIME_MULTIPLIER = 1.5;
        final double OVERTIME_THRESHOLD = 40.0;

        System.out.println("=== Paycheck & Overtime Calculator ===");

        // TODO 2: Read employee name (String)
        System.out.print("Employee name: ");
        String name = input.nextLine();

        // TODO 3: Read hours (double) and hourly rate (double)
        System.out.print("Hours worked: ");
        double hours = input.nextDouble();

        System.out.print("Hourly rate ($): ");
        double rate = input.nextDouble();

        // TODO 4: Read retirement percent as int (e.g., 5 means 5%)
        System.out.print("Retirement contribution percent (0–100): ");
        int percent = input.nextInt();

        // TODO 5: Read Y/N char for whether to print a detailed stub
        System.out.print("Print detailed pay stub? (Y/N): ");
        char printFlag = input.next().toUpperCase().charAt(0);

        // TODO 6: Validate inputs 
        if (hours < 0 || rate < 0 || percent < 0 || percent > 100) {
        	System.out.println("Invalid input.");
        	System.out.println("Hours and rate must be >= 0, and percent must be between 0 and 100.");
        	input.close();
        	return;
        }

        // TODO 7: Compute regularHours and overtimeHours
        double regularHours = Math.min(hours,  OVERTIME_THRESHOLD);
        double overtimeHours = Math.max(hours - OVERTIME_THRESHOLD, 0);

        // TODO 8: Compute grossPay using overtime rules
        double grossPay = (regularHours * rate) + (overtimeHours * rate * OVERTIME_MULTIPLIER);

        // TODO 9 (Type conversion demo): retirementRate = percent / 100.0
        double retirementRate = percent / 100.0;

        // TODO 10: Compute deduction and net pay
        double retirementDeduction = grossPay * retirementRate;
        double netPay = grossPay - retirementDeduction;

        // TODO 11: Print results (always print net pay)
        System.out.println("\n--- Pay Results ---");
        System.out.printf("Net pay: $%.2f%n",  netPay);
        if (printFlag == 'Y') {
        	System.out.println("\n--- Detailed Pay Stub ---");
        	System.out.printf("Employee: %s%n", name);
        	System.out.printf("Hours worked: %.2f%n", hours);
        	System.out.printf("Regular hours: %.2f%n", regularHours);
        	System.out.printf("Overtime hours: %.2f%n", overtimeHours);
        	System.out.printf("Hourly rate: $%.2f%n", rate);
        	System.out.printf("Gross pay: $%.2f%n", grossPay);
        	System.out.printf("Retirement percent: %d%%%n",  percent);
        	System.out.printf("Retirement deduction: $%.2f%n", retirementDeduction);
        	System.out.printf("Net pay: $%.2f%n", netPay);
        }
        

        // TODO 12: Add comments explaining your formulas and decisions.
        // Overtime uses 1.5x multiplier after 40 hours to reflect time-and-a-half pay.
        // Percent / 100.0 converts the whole-number percent into a decimal rate for multiplication.

        input.close();
    }
}