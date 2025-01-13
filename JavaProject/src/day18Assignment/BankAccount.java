package day18Assignment;
 

//Abstract class:BankAccount
abstract class BankAccount 
{
int accountNumber;
double balance;
	
//Abstract method:
public abstract void calculateinterest();


//Constructor 

public BankAccount(int accountNumber,double balance)
{
	this.accountNumber=accountNumber;
	this.balance=balance;
	
}
//Non-abstract method

public void deposit(double amount)
{
	balance= balance + amount;   // or balance += amount;
	
	System.out.println("Deposited:"+amount+ ", New Balance:"+balance);
}

public void withdraw(double amount)
{
	if(balance>=amount)
	{
		balance = balance-amount;  //or balance -=amount;
		System.out.println("With drawn:"+amount+", Remaining balance:"+balance);
	}
	else
	{
		System.out.println("Insuffient amount");
	}
	
}
//final method
public final void display()
{
	System.out.println("Account balance:"+balance);
}

//static method

public static void bankDetails()
{
System.out.println("Welcome to XYZ bank");
}

}
