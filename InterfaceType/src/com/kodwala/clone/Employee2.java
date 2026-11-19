package com.kodwala.clone;

import javax.crypto.SealedObject;

public class Employee2 implements Cloneable{
   
	int employeeId;
	String employeeName;
	Address address;
	public Employee2(int employeeId, String employeeName, Address address) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.address = address;
	}
	@Override
	protected Object  clone()throws CloneNotSupportedException{
		return super.clone();
	}
}

