package com.exception.ex;

public class Demo {
	
	//Java Methods --  1000 - 
	
	//Servlet --  Spring -- JDBC
	
	//Ram ---------------- Shyam - 
	void add() throws ArithmeticException , NullPointerException 
	{
		int x=10;
		
		System.out.println(x/0);
	}
	
	public static void main(String[] args) {
		
		Demo d=new Demo();
		try {
		d.add();
		}catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		}
	}

}
