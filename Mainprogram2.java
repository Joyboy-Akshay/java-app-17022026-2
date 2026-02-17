package com.codegnan.javaapp16022026.program;

import java.util.Scanner;

public class Mainprogram2 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter Employee ID: ");
		int inputEmployeeID = scanner.nextInt();
		System.out.print("Enter Frist name: ");
		String inputFirstName = scanner.next();
		System.out.print("Enter Last name: ");
		String inputLastName = scanner.next();
		System.out.print("Enter Gender: ");
		String inputGender = scanner.next();
		System.out.print("Enter Weight: ");
		double inputWeight = scanner.nextDouble();
		System.out.print("Is married? (type true or false): ");
		boolean inputMaritalStatus = scanner.nextBoolean();
		
		System.out.println();
		System.out.println("----------------------");
		
		System.out.println("Entered Details:");
		
		System.out.println("Employee ID: " + inputEmployeeID);
		System.out.println("First Name: " + inputFirstName);
		System.out.println("Last Name: " + inputLastName);
		System.out.println("Gender: " + inputGender);
		System.out.println("Weight: " + inputWeight);
		System.out.println("Is Married? " + inputMaritalStatus);
		
		scanner.close();
	}

}