package com.whatsapp.massage.pratice;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class ChildEmployee extends Person implements Externalizable {

	int empId;
	double salary;

	public ChildEmployee() {

	}

	@Override
	public void writeExternal(ObjectOutput out) throws IOException {
		out.writeObject(personName);
		out.writeObject(age);
		// Child class variable
		out.writeObject(empId);
		out.writeObject(salary);

	}

	@Override
	public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
		//parent class variable 
		
		personName = (String )in.readObject();
		age = in.readInt();
		
		// child class variable
		empId = in.readInt();
		salary = in.readDouble();
	}
}
