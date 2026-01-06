package com.inheritance;

public class RBI {

	double bankBalance;
	
	String accountHolderName;
	
	String ifscCode;
	
	String branchName;
	
	String accountNumber;
	
	RBI(String accountNumber,double bankBalance,String accountHolderName,String ifscCode,String branchName)
	{
		this.bankBalance=bankBalance;
		this.accountHolderName=accountHolderName;
		this.ifscCode=ifscCode;
		this.branchName=branchName;
		this.accountNumber=accountNumber;
	}
	
	
	void showCustomerDetails()
	{
		System.out.println("Name     : "+accountHolderName);
		System.out.println("AcNo     :"+accountNumber);
		System.out.println("IFSC     :"+ifscCode);
		System.out.println("balance  :"+bankBalance);
		System.out.println("BranceName :"+branchName);
		

	}
	
	void calculateYearlyInterest()
	{
		//100 Line code
		//4.5 Interast  - research
		
		System.out.println("Total Interst : ");
	}
	
	void deposit(double amount)
	{
		//20 Line code
		//assignment
		
		if(amount > 0)
		{
			bankBalance +=amount;
		}
		else
		{
			System.out.println("Invalid amount");
		}
	}
	
	void withdraw()
	{
		// 20 line code 
		//assignment
	}
}
