package com.kodewala.collection.pratice5;
import java.util.Objects;
public class BankEmployee {

	private int employeeId;
	private String employeeName;

	// Constructor
	public BankEmployee(int employeeId, String employeeName) {
		this.employeeId = employeeId;
		this.employeeName = employeeName;
	}

	// Getter
	public int getEmployeeId() {
		return employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	// Overriding hashCode()
	@Override
	public int hashCode() {
		return Objects.hash(employeeId);
	}

	// Overriding equals()
	@Override
	public boolean equals(Object obj) {

		if (this == obj) {
			return true;
		}

		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}

		BankEmployee other = (BankEmployee) obj;

		return this.employeeId == other.employeeId;
	}

	// toString()
	@Override
	public String toString() {
		return "Employee ID: " + employeeId + ", Name: " + employeeName;
	}
}
 