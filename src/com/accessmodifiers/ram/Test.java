package com.accessmodifiers.ram;

 public class Test {
	
	 private Test()
	{
		
	}

	private int id=11;
	
	
	private  void m1()
	{
		
	}
	public static void main(String[] args) {
		
		Test t=new Test();
		System.out.println(t.id);
		t.m1();
	}
}
