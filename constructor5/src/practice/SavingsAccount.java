package practice;

public class SavingsAccount extends BankAccount{
	
	
	double interestRate;
	public SavingsAccount(String accountNumber,int balance,double interestRate) {
		
		super (accountNumber,balance);
		this .interestRate = interestRate;
	} 
	void accountDetails() {
		
		System.out.println("Account Number :"+accountNumber);
		System.out.println("Balance: "+balance);
		System.out.println("Interest Rate: "+interestRate);
	}
}


