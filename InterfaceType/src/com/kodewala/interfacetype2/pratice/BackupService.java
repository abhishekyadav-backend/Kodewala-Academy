package com.kodewala.interfacetype2.pratice;

public class BackupService {
	
	public void BackupRecord(Object record) {
		if (record instanceof IBackupEligible) {
			System.out.println("Recording is eligible for backup");
		}else {
			System.out.println("Record is not eligible for backup");
		}
	}
	
	
   
	public static void main(String[] args) {
		
		BackupService service = new BackupService();
		
		EmployeeRecord emp = new EmployeeRecord(101,"Abhi");
		
		TemporaryRecord temp = new  TemporaryRecord(102, "Abhishek");
		
		service.BackupRecord(emp);
		
		service.BackupRecord(temp);
	}
}
