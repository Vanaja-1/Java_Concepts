package day18Assignment;

public class BankDemo {

	public static void main(String[] args) {
		 
		//BankAccount ba= new CurrentAccount(12345, 120);
		//ba.accountNumber=2345;
		
		BankAccount savingsaccount = new SavingsAccount(012345670, 50000, 200);
		
		BankAccount.bankDetails(); //static method so directly access through class name
		savingsaccount.withdraw(100.0);
		savingsaccount.deposit(200.0);
		savingsaccount.display();
		savingsaccount.calculateinterest();
		
		System.out.println("-----------------------");
		
		BankAccount currentaccount= new CurrentAccount(12345, 120);
		
		BankAccount.bankDetails();
		currentaccount.withdraw(120);
		currentaccount.deposit(100);
		currentaccount.display();
		currentaccount.calculateinterest();

	}

}
