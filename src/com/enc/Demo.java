package com.enc;

public class Demo {

	public static void main(String[] args) {
		
		User user=new User();
		
//		user.username="Ram";
		user.setPassword("1212");
		
		user.setUsername("Ram");
		System.out.println(user.getUsername());
//		System.out.println(user.password);
	}
}
