package com.classandobject;

public class Student {

	//Instance Variable - Blue and Static variable => Global Variables
	//Instance variable have only default value
	int id;
	
	String name;
	
	double marks;
	
	//40 Variables
	public static void main(String[] args) {
		
		//Local Variable - Brown
		Student s1 = new Student();
//		System.out.println(s1); //com.classandobject.Student@65b3120a  Address of Object
		
		s1.id=1;
		s1.name="Ram";
		s1.marks=34.34;
		
		System.out.println(s1.id);
		System.out.println(s1.name);
		System.out.println(s1.marks);
		
		System.out.println();
		
		Student s2=new Student();
		s2.id=2;
		s2.name="Aakash";
		s2.marks=67.67;
		System.out.println(s2.id);
		System.out.println(s2.name);
		System.out.println(s2.marks);
		
		System.out.println();
		
		Student s3=new Student();
		s3.id=3;
		s3.name="Ravi";
		s3.marks=54.45;
		
		System.out.println(s3.id);
		System.out.println(s3.name);
		System.out.println(s3.marks);
		
	}
}

