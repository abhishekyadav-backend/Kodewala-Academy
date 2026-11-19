package com.kodewala.inheritance.pratice.multi;

import java.net.CookieManager;

public class Test1 {
	public static void main(String[] args) {
		Manager1 m = new Manager1(); 
	
		 m.name = "Abhishek";
		 m.employeeId = 101;
		 m.department = "java Backend";
		 
		m.displayName();
		m.displayEmployeeId();
		m.displayDepartment();
	}
}
