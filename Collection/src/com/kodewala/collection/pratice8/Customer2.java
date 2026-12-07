package com.kodewala.collection.pratice8;

import java.util.Objects;

public class Customer2 {

	int customerId;
	String customerName;

	public Customer2(int customerId, String customerName) {
		super();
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
		Customer2 other = (Customer2) obj;
		return customerId == other.customerId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(customerId);
	}

	@Override
	public String toString() {
		return customerId + " " + customerName;
	}
}
