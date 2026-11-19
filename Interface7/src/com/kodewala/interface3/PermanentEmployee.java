package com.kodewala.interface3;

public class PermanentEmployee implements ISalary {

	@Override
	public int calculateSalary(int basicSalry, int bonus) {
		int totalSalary = basicSalry + bonus;
		return totalSalary;
	}

	@Override
	public void displayDepartment(String department) {
		
		System.out.println("Permanent Employee Department:"+department);
	}

}
