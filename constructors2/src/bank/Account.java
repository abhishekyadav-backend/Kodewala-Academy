package bank;

public class Account {

	int accountNumber;
	double balance;

	// constructor
	public Account(int accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	public void deposite(double amount) {
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Balance: " + balance);
	}
}
