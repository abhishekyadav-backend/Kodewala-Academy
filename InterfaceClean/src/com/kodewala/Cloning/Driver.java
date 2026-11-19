package com.kodewala.Cloning;

public class Driver {

	public static void main(String[] args) throws CloneNotSupportedException
	{

		Address address = new Address("16th Main", "27th Cross", "Banglore");
		Employee emp1 = new Employee("kodewala", "kw123", address);

		Employee clonedEmp = (Employee) emp1.clone(); 
		
		emp1.address.city ="hyd";
		
		System.out.println(emp1.address.city);
		System.out.println(clonedEmp.address.city);
	}
}