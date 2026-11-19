package com.kodewala.interfacetype2.pratice;

public class PaymentProcessor {

	public void processPayment(Object payment) {
		
		if (payment instanceof IApprovedPayment2) {
			System.out.println("Payment is approved");
			
			
			if (payment instanceof UPIPayment2) {
              UPIPayment2 upi = (UPIPayment2)payment;
              upi.markePayment(50000);
			} 
		}else {
			System.out.println("Payment is not approved");
		}
	
	
	}
	public static void main(String[] args) {

		PaymentProcessor processor = new PaymentProcessor();

		UPIPayment2 upi = new UPIPayment2();
		CashPayment cash = new CashPayment();

		processor.processPayment(upi);
		processor.processPayment(cash);

	}

}
