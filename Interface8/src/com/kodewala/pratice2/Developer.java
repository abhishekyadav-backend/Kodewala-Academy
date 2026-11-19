package com.kodewala.pratice2;

public class Developer implements IEmployee {

	@Override
	public void calcuateSalary(int basicSalary) {
		int result = basicSalary+ 500;
		System.out.println("This is  My Salary:"+result);
		
	} 
	@Override 
	public void employeeBenefits() {
		System.out.println("Developer recive health insurce and performance bonus");
	}

}
