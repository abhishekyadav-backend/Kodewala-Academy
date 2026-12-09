package com.kodewala.collection.pratice8;

import java.util.Objects;

public class CustomerSystem {

	int customerId;
	String customerName;

	public CustomerSystem(int customerId, String customerName) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
	}

	@Override
	public int hashCode() {
		return Objects.hash(customerId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return false;
		}
		CustomerSystem other = (CustomerSystem) obj;
		return this.customerId == other.customerId;
	}   
	public void displayCustomer() {
		System.out.println(customerId+" - "+customerName);
	}
}
