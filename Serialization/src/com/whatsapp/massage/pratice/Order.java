package com.whatsapp.massage.pratice;

import java.io.Serializable;

public class Order  implements Serializable{
      
	private static final long serialVersionUID = 1L;
	int orderId;
	double amount;
	Customer customer;
}
