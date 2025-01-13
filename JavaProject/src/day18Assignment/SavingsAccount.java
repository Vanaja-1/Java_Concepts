package day18Assignment;

public class SavingsAccount extends BankAccount
{
 private double interestRate;
 
	public SavingsAccount(int accountNumber, double balance, double interestRate) 
	{
		super(accountNumber, balance);
		
		this.interestRate=interestRate;
		

	}

	@Override
	public void calculateinterest()
	{
	
	 double interest=balance * interestRate/100;
	 
	 balance =balance+interest; // or balance +=interest;
	 
	 System.out.println("Interest added:"+interest+", amount added:"+balance);
		
	}

	

	
}
