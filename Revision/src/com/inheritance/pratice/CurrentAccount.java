package com.inheritance.pratice;

public class CurrentAccount extends Account {

	public CurrentAccount(String holderName, double balance) {
		super(holderName, balance);
	}

	@Override
	public void withdraw(double amount) {

		if (getBalance() - amount >= -5000) {
			setBalance(getBalance() - amount);
		} else {
			System.out.println("Overdraft limit exceeded");
		}
	}

	public static void main(String[] args) {
		Account a1 = new SavingsAccount("Abhi", 5000);
		Account a2 = new CurrentAccount("Ravi", 2000);

		withdrawAndShow(a1, 4500);
		withdrawAndShow(a1, 3000);
		withdrawAndShow(a2, 6000);
		withdrawAndShow(a2, 2000);

	}

	static void withdrawAndShow(Account account, double amount) {
		account.withdraw(amount);
		System.out.println(account.getHolderName() + ":" + account.getBalance());
	}
}
