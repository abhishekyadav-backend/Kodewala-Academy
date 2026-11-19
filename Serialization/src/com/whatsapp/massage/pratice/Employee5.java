package com.whatsapp.massage.pratice;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class Employee5 implements Externalizable {
 int empId;
 String empName;
 double salary;
 public Employee5() {
	
 }
 @Override
 public void writeExternal(ObjectOutput out) throws IOException {
	
	 out.writeObject(empId);
	 out.writeObject(empName);
	 out.writeObject(salary);
	
 }
 @Override
 public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
	
	  
	 empId  = in.readInt();
	 empName = (String)in.readObject();
	 salary = in.readDouble();
 }
 
}
