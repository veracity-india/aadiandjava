package com.constructor;

public class Book {

	//7 days  PAID - 1500/-
	//Instance Variables
	int bookId;
	String bookName;
	String authorName;
	double bookPrice;
	
	//Parameterized Constructor
	Book(int bookId, String bookName, String authorName, double bookPrice)
	{
		this.bookId = bookId;
		this.bookName = bookName;
		this.authorName = authorName;
		this.bookPrice = bookPrice;
		
		show();
	}
	
	
//	void set(int bookId, String bookName, String authorName, double bookPrice)  //Local Variables
//	{
//		this.bookId = bookId;
//		this.bookName = bookName;
//		this.authorName = authorName;
//		this.bookPrice = bookPrice;
//	}
	
	void show()
	{
		System.out.println(bookId);
		System.out.println(bookName);
		System.out.println(authorName);
		System.out.println(bookPrice);
		
		System.out.println("-----------------------");
	}
	
	
	public static void main(String[] args) {
		
		//Anonymous Object
		
		//The Object which dont have any name is called Anonymous Object.
	     new Book(101, "Java Programming", "John Doe", 499.99);
		
	     new Book(102, "Python Programming", "Jane Smith", 599.99);
	     
	     new Book(103, "C++ Programming", "Alice Johnson", 699.99);
	     
	     new Book(104, "JavaScript Programming", "Bob Brown", 399.99);
		
	}
}
