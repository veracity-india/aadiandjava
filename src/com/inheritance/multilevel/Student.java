package com.inheritance.multilevel;

public class Student extends Human{

	int studentId;
	
	double marks;
	
	Student(int studentId,double marks,String name, int age, String address)
	{
		super(name,age,address);
		this.studentId=studentId;
		this.marks=marks;
		
	}
	
	void showStudent()
	{
		System.out.println("ID : "+studentId);
		System.out.println("Marks  "+marks);
		showHumanData();
	}
	
	
	
	
}
