package com.inheritance;

public class CollegeStudent extends Student {
   // 0 Properties
	
	
	public CollegeStudent(int id, String name, String address) {
		super(id,name,address); // calling parent class constructor
		System.out.println("CollegeStudent Constructor called");
	}
	
	public static void main(String[] args) {
		
		
		CollegeStudent c=new CollegeStudent(101,"Aadi","Pune");
		c.show();

	}
}
