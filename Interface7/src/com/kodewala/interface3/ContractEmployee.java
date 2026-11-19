package com.kodewala.interface3;

public class ContractEmployee  implements ISalary{

	@Override
	public int calculateSalary(int basicSalry, int bonus) {
		int totalSalary = basicSalry;
		return totalSalary;
	}

	@Override
	public void displayDepartment(String department) {
		System.out.println("Contract Employee Department:"+department);
	}

}
