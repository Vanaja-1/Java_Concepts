package day12Assignment;


/*
 * 1. Library Management System
Objective: Create a simple library management system to track books and their availability.
• Class Book:
o Fields: String title, String author, boolean isAvailable
o Constructors:
▪ A default constructor.
▪ A parameterised constructor to initialise all fields.
o Methods:
▪ borrowBook(): Sets isAvailable to false if the book is available.
▪ returnBook(): Sets isAvailable to true.
▪ printBookDetails(): Prints details of the book.

• Lab Task:
o Create a few Book objects using both constructors.
o Test borrowing and returning books, and print their details.
 */

public class Book {
	
	
	String title;
	String author;
	boolean isAvailable;
	//default constructor
	
	Book()
	{
		this.title= "unknown";
		this.author= "unknown";
		this.isAvailable= true;
	}
	Book(String title, String author, boolean isAvailable)
	{
		this.title=title;
		this.author=author;
		this.isAvailable=isAvailable;
	}
	
	//Methods
	void borrowBook()
	{
		if(isAvailable)
		{
			isAvailable=false;
			System.out.println("borrowBook:"+ title);
		}
		else
		{
			System.out.println("Book is not available:"+ title);
		}
	}
	void returnBook()
	{
		if(!isAvailable)
		{
			isAvailable=true;
			System.out.println("returnBook:"+ title);
		}
		else
		{
			System.out.println("Book is not borrowed:"+ title);
		}
	}
	void printBookDetails()
	{
		System.out.println("Title:" + title + ", Author:"+author+ ", Available:"+isAvailable);
		
	}

	public static void main(String[] args) {
		
		Book book1 = new Book("Horrid Henry's", "Tony Ross", true);
		
		Book book2 = new Book();
		
		book1.printBookDetails();
		book1.borrowBook();
		
		book1.printBookDetails();
		book1.returnBook();
		
	//	book1.printBookDetails();
		
		
		book2.title= "wicky";
		book2.author= "Paul";
		book2.printBookDetails();
	

	
		/*
	  String title;
	    String author;
	    boolean isAvailable;

	    // Default constructor
	    Book() {
	        this.title = "Unknown";
	        this.author = "Unknown";
	        this.isAvailable = true;
	    }

	    // Parameterized constructor
	    Book(String title, String author, boolean isAvailable) {
	        this.title = title;
	        this.author = author;
	        this.isAvailable = isAvailable;
	    }

	    // Method to borrow the book
	    void borrowBook() {
	        if (isAvailable) {
	            isAvailable = false;
	            System.out.println("Book borrowed: " + title);
	        } else {
	            System.out.println("Book not available: " + title);
	        }
	    }

	    // Method to return the book
	    void returnBook() {
	        if (!isAvailable) {
	            isAvailable = true;
	            System.out.println("Book returned: " + title);
	        } else {
	            System.out.println("Book was not borrowed: " + title);
	        }
	    }

	    // Method to print book details
	    void printBookDetails() {
	        System.out.println("Title: " + title + ", Author: " + author + ", Available: " + isAvailable);
	    }

	    public static void main(String[] args) {
	        Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", true);
	        Book book2 = new Book();

	        book1.printBookDetails();
	        book1.borrowBook();
	        book1.printBookDetails();
	        book1.returnBook();
	        book1.printBookDetails();
	        
	        book2.title = "1984";
	        book2.author = "George Orwell";
	        book2.printBookDetails();
	        */
	    }
	

	}


