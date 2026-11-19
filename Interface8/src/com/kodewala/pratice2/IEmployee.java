package com.kodewala.pratice2;

public interface IEmployee {
	void calcuateSalary(int basicSalary);

	default void employeeBenefits() {
		System.out.println("Employee are eliglibe for company benefits");
	}

	static void comanyPolicy() {
		System.out.println("Comany follows standerd HR policies");
	}
}
