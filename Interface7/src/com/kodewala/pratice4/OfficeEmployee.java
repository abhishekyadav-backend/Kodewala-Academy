package com.kodewala.pratice4;

public class OfficeEmployee implements IAttendance {

	@Override
	public void markAttendance(String employeeName) {
		
		System.out.println("Employee Name:"+employeeName);
	}

	@Override
	public void checkAttendance(int employeeId) {
		
		System.out.println("EmployeeId:"+employeeId);
	}

	@Override
	public void calculateWorkingDays(int totalDays, int presentDays) {
		System.out.println("Total Days:"+totalDays);
		System.out.println("Present Days :"+presentDays);
	}

}
