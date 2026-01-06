package com.abstraction.Interface;

public interface Test {

	  int id = 101;  //static variable => public static final 

	  public static final int age = 23;
	  
	  
	   void login(); // public abstract
	   
	   public abstract void register();
	   
	   //Java 8 features
	   //static method 
	   
	   static void m1()
	   {
		  m3();
		  System.out.println("Static method"); 
	   }
	   
	   
	   //default
	   default void m2()
	   {
		  
		   System.out.println("Default methods");
	   }
	   
	   //private
	   private static void m3()
	   {
		  System.out.println("Private methods"); 
	   }
}
