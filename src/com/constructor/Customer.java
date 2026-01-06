package com.constructor;

public class Customer {

	
//	void m1()
//	{
//		this();
//	}
	
	//Constructor Overloading 
	//To Achieve Constructor Chaining in Java
	Customer() {
		this(10);  // calling 1 parameterized constructor
		
		System.out.println("0 Parameterized Constructor");
		
	}

	Customer(int a) {
		this(10,20); // calling 2 parameterized constructor
		System.out.println("1 Parameterized Constructor");
	}

	Customer(int a,int b) {
		
		System.out.println("2 Parameterized Constructor");
	}
	
	public static void main(String[] args) {
		
		Customer c=new Customer();  //0 Parameterized Constructor
		
//		Customer c1=new Customer();  //0 Parameterized Constructor
//		Customer c2=new Customer(10); //1 Parameterized Constructor
//		Customer c3=new Customer(10,20); //2 Parameterized Constructor
		
		// I want call 3 constructor in single object creation
	}
}
