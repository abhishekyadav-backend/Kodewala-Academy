package com.kodewala.pratice2;

class Employee2 {
	void calculateSalary(int bonus) {
		System.out.println("Employee bonus:" + bonus);
	}
}

class Manager extends Employee2 {
	void calculateSalary(int bonus) {
		System.out.println("Developer bonus:" + bonus);
	}
}
