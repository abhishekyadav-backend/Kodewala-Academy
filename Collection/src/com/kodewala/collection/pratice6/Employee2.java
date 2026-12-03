package com.kodewala.collection.pratice6;

public class Employee2 {

	private int employeeId;
	private String employeeName;

	public Employee2(int employeeId, String employeeName) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
	}

	@Override
	public int hashCode() {

		return 100;
	}

	@Override
	 public boolean equals(Object obj) {

		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {

			return false;
		}
		Employee2 other = (Employee2) obj;
		return employeeId == other.employeeId;

	}

	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + "]";
	}

}
