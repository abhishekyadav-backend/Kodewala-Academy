package com.kodewala.strings1;

public class Driver {

	public static void main(String[] args) 
	{
		String firstNameString ="kodewala"; // obj created in scp ----->firstName's address --->xyz123
		String lastNamString ="kodewala";   // object with content "kodewala" already created
		                                   // and lastName will refer to existing object.
		                                   // lastNmae is also pointing to address xyz123
		
		// string city = new String("Banglore);
		
		System.out.println("firstName == lastName"); // == will compare the address of an object 
	}

}
