package com.polymorphism.overloading;

public class User {
	
	void show(int id,String username)
	{
		System.out.println("ID  : "+id);
		System.out.println("Username :"+username);
	}
	
	
	void show(int id,String username ,String password,String email)
	{
		System.out.println("ID  : "+id);
		System.out.println("Username :"+username);
		System.out.println("Password :"+password);
		System.out.println("Email  :"+email);
	}
	
	void show(int id,String username , String password , String email , String address , String mobileNo)
	{
		System.out.println("ID  : "+id);
		System.out.println("Username :"+username);
		System.out.println("Password :"+password);
		System.out.println("Email  :"+email);
		System.out.println("Adddress  :"+address);
		System.out.println("MoNo : " +mobileNo);
	}

	public static void main(String[] args) {
		
		User user=new User();
		user.show(11, "Ram");
		System.out.println();
		
		user.show(11, "Ram", "1212", "ram@gmail.com");
		
		System.out.println();
		
		user.show(11, "Ram", "1212", "ram@gmail.com", "Pune", "9090909090");
	}
}
