package com.abstraction;

public abstract class Employee {

	Employee() {

	}

	int id;

	static String companyName;
	
	void show()
	{
		
	}
	
	static void m1()
	{
		
	}
	abstract int add();  //addition code hide
	
	abstract String getName(String name);   //hide
	
	abstract void work();  //work code hide
	
	abstract void login(String username,String password); //login code hide
}
