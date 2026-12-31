package com.polymorphisam;

abstract class Account {

	double balance;

	public Account(double balance) {
		super();
		this.balance = balance;
	}

	abstract void withdraw(double amount);

}

class SavingsAccount extends Account {

	public SavingsAccount(double balance) {
		super(balance);

	}

	@Override
	void withdraw(double amount) {

		if (balance >= 1000) {
			balance -= amount;
			System.out.println("Saving : withdrawn" + amount + ", Balance" + balance);
		} else {
			System.out.println("Saving :withdrawal of " + amount + "failed");
		}
	}

}

class CurrentAccount extends Account {

	public CurrentAccount(double balance) {
		super(balance);

	}

	@Override
	void withdraw(double amount) {
		if (balance - amount >= -5000) {
			balance -= amount;
			System.out.println("Current:Withdrawn");
		} else {
			System.out.println("Current:Withdrawal of" + amount);
		}

	}
  
	
	    public static void main(String[] args) {
	        Account savings = new SavingsAccount(5000);
	        Account current = new CurrentAccount(2000);

	        savings.withdraw(4500);
	        savings.withdraw(2000);
	        current.withdraw(6000);
	    }
	}

