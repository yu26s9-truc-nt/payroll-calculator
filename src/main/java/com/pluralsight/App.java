package com.pluralsight;
import java.util.Scanner;

public class App {
  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter employee name: ");

    String name = scanner.nextLine();
    System.out.print("Enter hours worked: ");
    double hoursWorked = scanner.nextDouble();
    System.out.print("Enter pay rate: ");
    double payRate = scanner.nextDouble();

    double overtimeHoursWorked = Math.max(0, hoursWorked - 40);
    double regularHoursWorked = hoursWorked - overtimeHoursWorked;
    double grossPay = (regularHoursWorked * payRate) + (overtimeHoursWorked * payRate * 1.5);
    System.out.println("Gross pay for " + name + " is $" + grossPay);

    scanner.close();
  }
}
