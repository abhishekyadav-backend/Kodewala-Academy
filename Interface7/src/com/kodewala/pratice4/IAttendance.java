package com.kodewala.pratice4;

public interface IAttendance {

	void markAttendance(String employeeName);

	void checkAttendance(int employeeId);

	void calculateWorkingDays(int totalDays, int presentDays);

}
