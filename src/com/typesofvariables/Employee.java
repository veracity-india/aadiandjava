package com.typesofvariables;

public class Employee 
{
	
	//Student => (uniform , Rules , collegeName), (studentName, studentId, studentMarks)
	
	
	 int id;  //instance variable
	 
	 String name; //instance variable
	 
	 double salary; //instance variable
	 
	 static String companyName; //static variable
	 
	 //instance variable + Static Variable  = class variable / Global Variable
	 
	 void work(int i) //Local Variable  / Method Level Variable
	 {
		 int x=10;  //local variable / Method Level Variable
//	    System.out.println(a);
		 
		 //to perform temporary operations
		 
		 int y=20;  //local variable / Method Level Variable
		 
		 System.out.println("Addition : "+(x+y));
	 }
	 
	 
	 void show()
	 {
		 int a=100;  //local variable / Method Level Variable
//		 System.out.println(x);
	 }
	 
	 
	 void login()
	 {
		 
	 }
	 
	 void register()
	 {
		 
	 }
	 
	 void home()
	 {
		 
	 }
	 public static void main(String[] args) {
		
		 //1000LINES OF CODE   / Login   Register ,Home  About  COntactUS
//		 System.out.println(x);
		 Employee.companyName="TCS";
		  
		 Employee emp1 = new Employee();
		 emp1.id = 101;
		 emp1.name = "John";
		 emp1.salary = 45000;
		 
		 System.out.println(companyName);
		 System.out.println(emp1.id);
		 System.out.println(emp1.name);
		 System.out.println(emp1.salary);
		 
		 System.out.println("-------------------");
		 
		 Employee emp2 = new Employee();
		 emp2.id = 102;
		 emp2.name = "Alice";
		 emp2.salary = 55000;
		 
		 System.out.println(companyName);
		 System.out.println(emp2.id);
		 System.out.println(emp2.name);
		 System.out.println(emp2.salary);
	}
	 
	

}
