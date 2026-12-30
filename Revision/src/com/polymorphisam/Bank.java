package com.polymorphisam;

public class Bank {

	double getInterestRate() {
		return 0.0;
	}
}

class SBI extends Bank {
	@Override
	double getInterestRate() {
		return 6.5;
	}
}

class ICICI extends Bank {
	@Override
	double getInterestRate() {
		return 6.8;
	}
}

class HDFC extends Bank {
	@Override
	double getInterestRate() {
		return 7.0;
	}

	public static void main(String[] args) {
		Bank[] banks = { new SBI(), new HDFC(), new ICICI() };

		for (Bank b : banks) {
			System.out.println(b.getClass().getSimpleName() + "interest rate:" + b.getInterestRate() + "%");
		}
	}
}
