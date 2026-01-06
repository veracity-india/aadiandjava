package com.inheritance;

public class SBI extends RBI{

	SBI(String accountNumber,double bankBalance,String accountHolderName,String ifscCode,String branchName)
	{
		super(accountNumber,bankBalance,accountHolderName,ifscCode,branchName);
	}
	public static void main(String[] args) {
		
		SBI c1=new SBI("38804228386",20000.00,"Aadi","SBIN0012239","Tambri Vibhag , Dharashiv");
		
		c1.calculateYearlyInterest();
		c1.deposit(500);
		c1.withdraw();
		c1.showCustomerDetails();
		
		System.out.println("==================================");
		SBI c2=new SBI("24824098824",10000.00,"Ravi","SBIN0012239","Tambri Vibhag , Dharashiv");
	
		c2.deposit(2000);
		c2.showCustomerDetails();
	
	}
}
