package com.whatsapp.massage.pratice;

import java.io.Serializable;

public class Product2 implements Serializable {

	private static final long serialVersionUID = 1L;
	int productId;
	String productName;
	double price;

	// Repalcement object before serialization
	private Object writeReplace() {

		Product replacement = new Product();

		replacement.productId = this.productId;
		replacement.productName = "Replacement Product";
		replacement.price = this.price;

		return replacement;
	}

}
