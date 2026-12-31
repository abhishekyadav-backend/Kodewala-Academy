package com.polymorphisam;

interface IPaymentSystem {

	void pay(double amount);

	class UpiPayment implements IPaymentSystem {

		@Override
		public void pay(double amount) {
			System.out.println("Paid" + amount + "using UPI");
		}

	}

	class CardPayment implements IPaymentSystem {

		@Override
		public void pay(double amount) {
			System.out.println("Paid" + amount + "using Card");

		}

	}

	class CashPayment implements IPaymentSystem {

		@Override
		public void pay(double amount) {
			System.out.println("Paid" + amount + "using Cash");

		}

	}

	public static void main(String[] args) {
		IPaymentSystem[] payments = { new UpiPayment(), new CardPayment(), new CashPayment() };

		for (IPaymentSystem p : payments) {
			p.pay(500);

		}

	}
}
