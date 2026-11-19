package com.kodewala.inheritance.pratice;

public class EmployeeManagement {
	String employeeId;
	String employeename;
	int salary;

	public EmployeeManagement(String employeeId, String employeename, int salary) {
		super();
		this.employeeId = employeeId;
		this.employeename = employeename;
		this.salary = salary;
	}

	void displayEmployeeManagementDetail() {
		System.out.println("Employee ID :" + employeeId);
		System.out.println("Employee Name:" + employeename);
		System.out.println("Salary:" + salary);
	}
}

class Developer extends EmployeeManagement {
        String programmingLanguage;
        String projecctName;
        
		public Developer(String employeeId, String employeename, int salary, String programmingLanguage,
				String projecctName) {
			super(employeeId, employeename, salary);
			this.programmingLanguage = programmingLanguage;
			this.projecctName = projecctName;
		}
		void displayDeveloperDetail() {
			System.out.println("ProgrammingLanguage:"+programmingLanguage);
             System.out.println("Projecct Name:"+projecctName);
		}
        
}