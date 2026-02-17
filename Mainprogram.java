package com.codegnan.javaapp16022026.program;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
	
public class Mainprogram {
	
	public static void main(String[] args) {
		try(InputStreamReader inputStreamReader = new InputStreamReader(System.in);
			BufferedReader bufferedReader = new BufferedReader(inputStreamReader);) {
			System.out.print("Enter Employee ID: ");
		String inputEmployeeID = bufferedReader.readLine();
		
		System.out.print("Enter First name: ");
        String inputFirstName = bufferedReader.readLine();
        
        System.out.print("Enter Last name: ");
        String inputLastName = bufferedReader.readLine();
        
		System.out.print("Enter Gender: ");
		String inputGender = bufferedReader.readLine();
		
		System.out.print("Enter Weight: ");
		String inputWeight = bufferedReader.readLine();
		
		System.out.print("Is married? (type true or false): ");
		String inputMaritalStatus = bufferedReader.readLine();
		
		System.out.println();
		System.out.println("----------------------");
		
		System.out.println("Entered Details:");
		
		System.out.println("Employee ID: " + inputEmployeeID);
		System.out.println("First Name: " + inputFirstName);
		System.out.println("Last Name: " + inputLastName);
		System.out.println("Gender: " + inputGender);
		System.out.println("Weight: " + inputWeight);
		System.out.println("Is Married? " + inputMaritalStatus);
		} catch (IOException ioEx) {
			ioEx.printStackTrace();
		}
	}

}

