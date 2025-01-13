package day0;

public class Practise {

	public static void main(String[] args) {
	
		
		//int a = 10 + '5'; 
		//System.out.println(a); 
//Using If else conditional statement	
		int i=20;
		
//Integer is even or odd
        if(i%2==0)
		{
			System.out.println(i+ " :is even");
		}
		else
		{
			System.out.println(i+" :is odd");
		}
//Integer is positive or negative
		
		if(i>0)
		{
			System.out.println(i+" :positive");
		}
		else if(i<0)
		{
			System.out.println(i+" :negative");
		}
		else
		{
			System.out.println(i+ " : is Zero");
		}
//if the person is eligible to vote.	
		
		if(i>=18)
		{
			System.out.println(i+" :Eligible to vote");
		}
		else
		{
			System.out.println(i+" :Not eligible to vote");
		}
//checks if it is a leap year.
		
		int j=2024;
		
		if(j%4==0)
		{
			System.out.println(j+" :Leap year");
		}
		else
		{
			System.out.println(j+": Not a leap year");
		}
		
//checks if it is an uppercase letter.
		
		char c='l';
		if(c>='A' && c<='Z')
		{
			System.out.println(c+" :is Uppercase");
		}
		else 
		{
			System.out.println(c+" :is Lowercase");
		}
		
//checks if the number is a multiple of 10.	10,20,30,40....
		if(i%10==0)
		{
			System.out.println(i+" :is multiple of 10");
		}
		else
		{
			System.out.println(i+" :is not a multiple of 10");
		}
		
		
//checks if the person is a teenager (age between 13 and 19).
		
		int age=19;
		
		if(age<=13)
		{
			System.out.println(age+": is not a teenager");
		}
		else if(age<=19)
		{
			System.out.println(age+ ": is a teenager");
		}
		else if(age>=19)
		
		{
			System.out.println(age+" :over 20");
		}
//takes two integers as input and prints the larger number.
		
		int a=12;
		int b=90;
		if(a>b)
		{
			System.out.println("a is larger");
			
		}
		else
		{
			System.out.println("b is larger");
		}
		
//that takes an age as input and checks if the person is eligible for a senior citizen discount (age >= 60).
		
	int person_age =20;
	
	if(person_age>=60)
	{
		System.out.println(person_age+ " :The person is eligible for a senior citizen discount");
	}
	else
	{
		System.out.println(person_age+ " :The person is not eligible for a senior citizen discount");
	}
		
//Using Switch case
	
//Write a program that takes an integer (1-7) as input and prints the corresponding day of the week.
	
		int day= 6;
		
		switch(day)
		{
		case 1: System.out.println("Sunday"); break;
	    case 2: System.out.println("Monday"); break;
	    case 3: System.out.println("Tuesday"); break;
	    case 4: System.out.println("Wednesday"); break;
	    case 5: System.out.println("Thrusday"); break;
	    case 6: System.out.println("Friday"); break;
	    default:System.out.println("Saturday");
		}
		
//Write a program that takes an integer (1-12) as input and prints the corresponding month name
				
int month= 10;
		
		switch(month)
		{
		case 1: System.out.println("January"); break;
	    case 2: System.out.println("February"); break;
	    case 3: System.out.println("March"); break;
	    case 4: System.out.println("April"); break;
	    case 5: System.out.println("May"); break;
	    case 6: System.out.println("June"); break;
	    case 7: System.out.println("July"); break;
	    case 8: System.out.println("August"); break;
	    case 9: System.out.println("Septermber"); break;
	    case 10: System.out.println("October"); break;
	    case 11: System.out.println("November"); break;
	    default:System.out.println("December");
		}
//Write a program that takes a score as input and displays the corresponding grade using a switch statement.
	
		int score= 60;
		
		
		switch(score/10)
		{
		case 10: 
		case 9: System.out.println("Grade A");break;
		case 8: 
		case 7:	System.out.println("Grade B");break;
		case 6:
		case 5: System.out.println("Grade C");break;
		case 4:
		case 3: System.out.println("Grade D");break;
		default: System.out.println("Grade E");break;
	
		}
		
//Write a program that takes an integer (1-12) as input and prints the corresponding season.
		
	int season = 8;
	
	switch(season)
	{
	    
	case 12:
	case 1:
	case 2:System.out.println("Winter");break;
	case 3:
	case 4:
	case 5:System.out.println("Spring");break;
	case 6:
	case 7:
	case 8: System.out.println("summer");break;
	case 9:
	case 10:
	default:System.out.println("Autumn");break;
	
	}
		
	
	
	
	}

}
