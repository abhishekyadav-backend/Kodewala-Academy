package com.whatsapp.massage.pratice;

import java.io.Serializable;

public class Employee2 implements Serializable {

	int empId;
	String empName;
	static String companyName;
	transient String password;
	double salary;
}
