package com.abstraction.Interface;

public class Demo implements Test{

	public void login()
	{
		System.out.println("Login");
	}
	
	public void register()
	{
		System.out.println("Register");
	}
	
	public static void main(String[] args) {
		
//		Test.id=111;
		Demo d=new Demo();
		d.login();
		d.register();
		d.m2();
//		d.m3(); //private can not access outside interface
		System.out.println(Test.id);
		System.out.println(Test.age);
		Test.m1();
		
	}
	
}
