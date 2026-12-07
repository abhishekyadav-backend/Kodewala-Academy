package com.kodewala.collection.pratice8;

import java.util.Objects;

public class Customer {

	int customerId;
	String customerName;

	public Customer(int customerId, String customerName) {

		this.customerId = customerId;
		this.customerName = customerName;
	}

	@Override
	public boolean equals(Object obj) {

		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Customer other = (Customer) obj;
		return customerId == other.customerId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(customerId);
	}
}
