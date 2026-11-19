package com.kodewala.pratice4;

public class AttendanceTest {
	public static void main(String[] args) {
       
		OfficeEmployee e1 = new OfficeEmployee();
		  e1.markAttendance("Abhi");
		  e1.checkAttendance(58);
		  e1.calculateWorkingDays(58, 26);
		  
		  System.out.println();
		  RemoteEmployee r1 = new RemoteEmployee();
		    r1.markAttendance("sk");
		    r1.checkAttendance(120);
		    r1.calculateWorkingDays(65, 60);
		    
	}
}
