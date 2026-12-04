package com.kodewala.collection.pratice6;

import java.util.Objects;

public class Transaction2 {

	private String transactionId;
	private String customerName;

	public Transaction2(String transactionId, String customerName) {
		super();
		this.transactionId = transactionId;
		this.customerName = customerName;
	}

	@Override
	public int hashCode() {

		return Objects.hash(transactionId);
	}

	@Override

	public boolean equals(Object obj) {

		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Transaction2 other = (Transaction2) obj;
		return Objects.equals(transactionId, other.transactionId);
	}

	@Override
	public String toString() {

		return "Transaction[transactionId=" + transactionId + ",customerName =" + customerName + "]";
	}
}
