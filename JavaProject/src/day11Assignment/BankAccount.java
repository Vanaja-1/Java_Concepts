package day11Assignment;

public class BankAccount {

	/*
	 *Assignment 4: Creating a Simple Bank Account Class
• Objective: Implement a class with more complex attributes and methods.
• Task:
o Create a BankAccount class with attributes: accountNumber, accountHolderName,
and balance.
o Implement methods:
▪ deposit(double amount) to add money to the account.
▪ withdraw(double amount) to subtract money from the account, checking for
sufficient balance.
▪ checkBalance() to display the current balance.
o In the main method, create a BankAccount
	 */
	
	//Attributes
	
	int accounNumber;
	String accountHolderName;
	double balance;
	double amount;
	
	//Methods
	void deposit(double amount)
	{
		if(amount>0)
		{
			balance=balance+amount;
			
		
		System.out.println("Deposit amount:"+amount);
		}
	}
	
void withdraw(double amount)

{
	if(amount>0 && amount<=balance)
	{
		balance=balance-amount;
	
	
	System.out.println("Withdraw amount:"+amount);
	}
}

void checkBalance()
{
	System.out.println("Current balance:"+balance);
}
	
	public static void main(String[] args) {
		
		BankAccount BA = new BankAccount();
		BA.accounNumber =1234567;
		BA.accountHolderName= "Mark";
		
		BA.balance=200;
		
		BA.checkBalance();

		BA.deposit(150.0);
		
		BA.withdraw(20.0);
		
		
		
	}

}
