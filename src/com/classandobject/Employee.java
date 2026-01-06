package com.classandobject;

public class Employee {
	
	int id;
	
	String name;
	
	double salary;
	
//	void set()
//	{
//		System.out.println("Set method");
//	}
	
//	void set(int i,String s,double d)  //parameter  Local Variable
//	{
//		id = i;
//		
//		name = s;
//		
//		salary = d;
//		
//		
//		show();
//	}
	
	//this way is reccommed
	void set(int id,String name,double salary)  //parameter  Local Variable
	{
		//this is used refer instance vairables of class
		//this we can use in the case where local variable name and instance variables name are same
		this.id = id;
		
		this.name = name;
		
		this.salary = salary;
		
		
		show();
	}
	
	void show()
	{
		System.out.println(id);
		System.out.println(name);
		System.out.println(salary);
	}
	
	public static void main(String[] args) {
		
		Employee e1=new Employee();  //Constructor
		e1.set(45,"Ram",60000.00); //argument
		
		
		Employee e2=new Employee();
		e2.set(34,"Aakash",34000.00); //argu
		
	}

}
