package com.kodewala.inheritance.pratice.multi;

public class Team  extends Department{
   public void displayTeam() {
	   System.out.println("Company:"+companyName);
		System.out.println("Location:"+location);
		System.out.println("Type:"+companyType);
		
		displayCompanyCode();
   }
}
