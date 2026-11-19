package com.whatsapp.massage.pratice;

import java.io.Serializable;

public class Employee2 implements Serializable {

	int employeeId;
	String employeeName;
	transient String password;
}
