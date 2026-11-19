package com.kodewala.pratice2;

 class Employee {
 protected void displayDetails() { // Parent ka method protected hai
	 System.out.println("Employee details");
 }
}
class Developer extends Employee{
	@Override
	public void displayDetails() { //Java mein overriding ke waqt access level ko kam nahi kar sakte,
		                            //lekin badha sakte hain.
		
		System.out.println("Developer details");
	}
}

