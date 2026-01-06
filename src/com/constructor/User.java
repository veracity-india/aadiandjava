package com.constructor;

public class User {
	
	//Non-Parameterized Constructor / Default Constructor
	//The Constructor which does not accept any parameters is called Non-Parameterized Constructor.
	 User()
	 {
		 System.out.println(" defualt Constructor Called");
	 }
	 
	 //Parameterized Constructor
	 //The Constructor which accepts parameters is called Parameterized Constructor.
	 User(int a)
	 
	 {
		 System.out.println("Constructor with one parameter Called: "+a);
	 }
	 
	 
	 void m1()
	 {
		 System.out.println("m1 method called");
	 }
	 
	 
	 public static void main(String[] args) {
		
		 
		 User u=new User();  //1
		 
		 
		 User u1=new User(20); //1
		
		 
		 User u2=new User(30); //1
		
	}

}
