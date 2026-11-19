package com.whatsapp.massage.pratice;

import java.io.Serializable;

public class Payment implements Serializable {

	protected static final long serialVersionUID = 1L;

	int paymentId;
	String paymentMode;
	double amount;

	private Object readResolve() {

		Payment replacement = new Payment();

		replacement.paymentId = this.paymentId;
		replacement.paymentMode = "UPI";
		replacement.amount = this.amount;

		return replacement;
	}
}
