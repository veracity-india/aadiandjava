package com.abstraction;

public class Student extends Employee{

	@Override
	int add()
	{
		return 100;
	}
	
	@Override
	
	String getName(String name)
	{
		return name;
	}
	
	@Override
	void work()
	{
		System.out.println("Working");
	}
	
	@Override
	void login(String username,String password)
	{
		System.out.println("Logi");
	}
	
	public static void main(String[] args) {
		
//		Employee e=new Employee();
		
		Student s2=new Student();
		s2.show();
		s2.id=11;
		Employee.m1();
		s2.add();
		s2.getName("Ram");
		s2.work();
		s2.login("aadi", "1221");
	}
}
