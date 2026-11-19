package com.kodewala.interfacetype2.pratice;

public class EmployeeRecord implements IBackupEligible {

	int id;
	String name;

	public EmployeeRecord(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

}
