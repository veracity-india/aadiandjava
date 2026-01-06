package com.enc;

public class User {
	
	
	//Security
	 private String username;
	
	 private  String password;
	 
	 public void setPassword(String password)
	 {
		 this.password=password;
	 }
	 
	 //getter
	 //Security
	 public String getUsername()
	 {
		 //conditions /validations
		 if(password.equals("1212"))
		 {
			 return username;
		 }
		 return "Password not match";
		 
	 }
	 
	 //setter
	 public void setUsername(String username)
	 {
		 //conditions /validations
		 if(password.equals("1212"))
		 {
		 this.username=username;
		 }else
		 {
			this.username="Password not matched";
		 }
	 }

}
