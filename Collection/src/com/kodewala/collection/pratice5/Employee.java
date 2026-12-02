package com.kodewala.collection.pratice5;

import java.util.Objects;

public class Employee {

	private int employeeId;
	private String employeeName;

	public Employee(int employeeId, String employeeName) {

		this.employeeId = employeeId;
		this.employeeName = employeeName;
	}

	@Override
	public int hashCode() {

		return Objects.hash(employeeId);
	}

	@Override
	public boolean equals(Object obj) {

		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;

		}
		Employee other = (Employee) obj;
		return employeeId == other.employeeId;

	}

	@Override
	public String toString() {
		return "Employee[employeeId=" + employeeId + ", employeeName=" + employeeName + "]";
	}
}
