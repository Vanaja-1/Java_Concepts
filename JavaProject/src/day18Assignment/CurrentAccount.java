package day18Assignment;

public class CurrentAccount extends BankAccount
{

	public CurrentAccount(int accountNumber, double balance)
	{
		super(accountNumber, balance);
		
	}

	@Override
	public void calculateinterest() {
		
		System.out.println("No interest is added for cuurent account.");
		
	}

}
