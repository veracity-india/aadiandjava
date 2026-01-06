package com.inheritance;

public class InstaUser extends User{

	int id=22;
	
	
	void bankBalance()
	{
		System.out.println("Bank Balance is 300000");
	}
	
	void show()
	{
		System.out.println(id); //OWN
		System.out.println(super.id); //PARENT
		bankBalance(); //OWN
		super.bankBalance(); //PARENT
	}
	
//	static void m3()
//	{
//		super.bankBalance(); //ERROR: non-static method cannot be referenced from a static context
//	}
	
	
	public static void main(String[] args) {
		
		InstaUser i=new InstaUser();
		i.show();
	}
}
