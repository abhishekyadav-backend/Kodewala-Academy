package com.kodewala.ploymorphism;

class Employee{
	public void markeIn() {
		System.out.println("Employee.markeIn().......Employee Marking In");
	}
}
class HRManager extends Employee{
	@Override
	public void markeIn()
	{
		System.out.println("HRManager.markeIn().....HRManager Marking IN");
	}
}

public class Driver2 { 
	 public static void main(String[] args) {
		
		/* Employee e1 = new Employee();  
		 * 
		 */
		 
		 Employee e2 = new HRManager(); //parent class can refer child class object
		 e2.markeIn(); // Same method will behave differently based on actual object
		               //1. at the time of compilation it will check the method's exits in class Employee
		               // 2.at the time of execution (while running ), it will call the method on  actual object
	}
}