package com.kodewala.inheritance.pratice.multi;

public class Company {
	public String companyName = "kodewala";
	protected String location = "Banglore";
	String companyType = "IT Company";
	private int companyCode = 101; 
	
	public void displayCompanyCode() {
		System.out.println("Company code:"+companyCode);
	}
}
