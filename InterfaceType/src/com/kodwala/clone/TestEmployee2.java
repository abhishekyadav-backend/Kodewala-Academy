package com.kodwala.clone;

public class TestEmployee2 {

	public static void main(String[] args) throws CloneNotSupportedException {
	
		        // Original Address object
		        Address address = new Address("Bangalore", "Karnataka");

		        // Original Employee object
		        Employee2 emp1 = new Employee2(101, "Rahul", address);

		        // Clone Employee object
		        EmployeeService service = new EmployeeService();

		        Employee2 emp2 = service.cloneEmployee2(emp1);

		        System.out.println("Original Employee City: " + emp1.address.city);
		        System.out.println("Cloned Employee City: " + emp2.address.city);

		        // Change cloned employee's address
		        emp2.address.city = "Hyderabad";

		        System.out.println("\nAfter changing cloned employee city:");

		        System.out.println("Original Employee City: " + emp1.address.city);
		        System.out.println("Cloned Employee City: " + emp2.address.city);

		        System.out.println("\nAre Employee objects same? " + (emp1 == emp2));

		        System.out.println("Are Address objects same? " + (emp1.address == emp2.address));
		    }
		}


