package com.kodewala.pratice;

class Employee {
	void calculateSalary() {
		System.out.println("Employee basic salary:Rs.30000");
	}
}

class Manager extends Employee {
	@Override
	void calculateSalary() {
		int basicSalary = 5000;
		int bonus = 1000;
		int totalSalary = basicSalary + bonus;

		System.out.println("Manager basic salary:Rs." + basicSalary);
		System.out.println("Manager bonus:Rs." + bonus);
		System.out.println("Manger total salary:Rs." + totalSalary);
	}
}

  