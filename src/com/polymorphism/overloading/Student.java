package com.polymorphism.overloading;

public class Student {

	//No of Parameter can be Different
	  void study(int i)  //1
	  {
		  System.out.println("Student is doing study using Mobile");
	  }
	  
	  void study() // 0
	  {
		  System.out.println("Student is doing study using laptop");
	  }
	  
	  void study(int i, int j) // 2
	  {
		  System.out.println("Student is doing study using Notebook");
	  }
	  
	  public static void main(String[] args) {
		
		  Student s1=new Student();
		  s1.study();
		  s1.study(12);
		  s1.study(23, 12);
	}
	
//	//Type of Parameter can be Different
//	  void study(int i)  //1
//	  {
//		  
//	  }
//	  
//	  void study(float j) // 1
//	  {
//		  
//	  }
//	  
//	  void study(long k) // 1
//	  {
//		  
//	  }
	
	//Sequence can be different
//	void study(int i,String s)  // 2
//	{
//		
//	}
//	
//	void study(String s, int i)  // 2
//	{
//		
//	}
//	
	
	
	
}

