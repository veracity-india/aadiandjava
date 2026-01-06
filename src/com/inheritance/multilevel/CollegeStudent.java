package com.inheritance.multilevel;

public class CollegeStudent extends Student {

	String collegeName;
	
	String year;
	
	CollegeStudent(String collgeName,String year,int studentId,double marks,String name, int age, String address)
	{
		super(studentId,marks,name,age, address);
		this.collegeName=collgeName;
		this.year=year;
		showClgStudent();
	}
	
	
	
	void showClgStudent()
	{
		System.out.println("ClgName : "+collegeName);
		System.out.println("Year : "+year);
		showStudent();
	}
}
