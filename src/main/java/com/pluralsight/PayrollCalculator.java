package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {

        Scanner payrollScanner = new Scanner(System.in);

        System.out.print("Enter your Name: ");
        String name = payrollScanner.nextLine();

        System.out.print("Enter the amount of hours you worked: ");
        float hours = payrollScanner.nextFloat();

        System.out.print("Enter your Pay Rate: ");
        float payRate = payrollScanner.nextFloat();

        double result = payRate * hours;

        System.out.println(name + " " + "your gross pay is: $" + result);

        payrollScanner.close();
    }
}
