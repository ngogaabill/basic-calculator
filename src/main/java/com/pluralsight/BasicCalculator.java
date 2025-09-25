package com.pluralsight;


import java.sql.SQLOutput;
import java.util.*;

public class BasicCalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        String input = scanner.nextLine();
        double firstNumber = Double.parseDouble(input);
        System.out.print("Enter the second number: ");
        input = scanner.nextLine();
        double secondNumber = Double.parseDouble(input);

        System.out.println("Possible Calculations: ");
        System.out.println("  (A)dd");
        System.out.println("  (S)ubtract");
        System.out.println("  (M)ultiply");
        System.out.println("  (D)ivide");
        System.out.println("Please select an option: ");
        char operation = scanner.next().charAt(0);

        double results;      //To hold an answer after operation computation
        if (operation == 'A') {
            results = firstNumber + secondNumber;
            System.out.println(firstNumber + " + " + secondNumber + " = " + results);
        } else if (operation == 'S') {
            results = firstNumber - secondNumber;
            System.out.println(firstNumber + " - " + secondNumber + " = " + results);
        } else if (operation == 'M') {
            results = firstNumber * secondNumber;
            System.out.println(firstNumber + " * " + secondNumber + " = " + results);
        } else if (operation == 'D') {
            results = firstNumber / secondNumber;
            System.out.println(firstNumber + " / " + secondNumber + " = " + results);
        } else {
            System.out.println("Wrong operation choice");   //If the char choice doesn't match the 4 operators print and error message
        }
    }
}
