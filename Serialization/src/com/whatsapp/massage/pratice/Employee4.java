package com.whatsapp.massage.pratice;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;

public  class Employee4  implements Externalizable{
   
	int empId;
	String empName;
	double salary;
	
	public void writeExternal(ObjectOutput out)throws IOException{
		
		out.writeInt(empId);
		out.writeObject(empName);
		out.writeDouble(salary);
	}
	@Override
	public void readExternal(ObjectInput in)throws IOException,ClassCastException, ClassNotFoundException{
		
		empId = in.readInt();
		empName = (String)in.readObject();
		salary = in.readDouble();
	}
	
		
	
}
