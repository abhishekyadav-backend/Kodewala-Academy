package com.kodewala.pratice.hierarchical;

public class TestEmployee1 {
  
	public static void main(String[] args) {
		
		Developer1 developer1 = new Developer1("Abhisek","101", "java");
		Tester1 tester1 = new Tester1("Rahul", "101", "Selenium"); 
		
		System.out.println("-----Developer Details-------");
		developer1.displayDeveloper();
		
		System.out.println("-----tester Details-------");
		tester1.displayTester();
	}
}
