package com.kodewala.pratice2;

public class Developer implements IEmployee {

	@Override
	public void calculateSalary(int salary) {
		
		System.out.println("My Payment is "+salary);
	} 
	public static void main(String[] args) {
		 Developer  d1 = new Developer();
		 d1.calculateSalary(10000000);
	}

}
