package com.kodewala.pratice;

 class Employee {
 void work() {
	System.out.println("Employee is working");
 }
}
class Developer extends Employee{
	@Override
	void work() {
		System.out.println("Developer is writing java code");
	}
} 
 