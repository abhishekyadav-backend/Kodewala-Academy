package com.kodewala.pratice4;

public class RemoteEmployee  implements IAttendance {

	@Override
	public void markAttendance(String employeeName) {
		System.out.println("Employee Name:"+employeeName);
		
	}

	@Override
	public void checkAttendance(int employeeId) {
		
		System.out.println("EmployeeID:"+employeeId);
	}

	@Override
	public void calculateWorkingDays(int totalDays, int presentDays) {
		
		System.out.println("Working Days:"+totalDays);
	}

}
