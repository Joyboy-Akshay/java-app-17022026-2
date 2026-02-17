package com.codegnan.javaapp16022026.program;

import java.io.Console;

public class Mainprogram3 {

	public static void main(String[] args) {
		Console console = System.console();
		
		if(console == null) {
			System.out.println("Console not available. Run from terminal, not IDE.");
			return;
		}
		
		System.out.print("Enter Email: ");
		String email = console.readLine();
		
		System.out.print("Enter Password: ");
		char[] passwordArray = console.readPassword();
		
		String password = new String(passwordArray);
		
		System.out.println();
		System.out.println("------Login Details------");
		
		System.out.println("Email: " + email);
		System.out.println("Password: " + password);
	}

}