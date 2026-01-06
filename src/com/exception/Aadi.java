package com.exception;

public class Aadi {
	
	double balance =1000;
	
	void deposit(double amount)
	{
		if(amount>0)
		{
			balance += amount;
			System.out.println("Deposited..."+balance);
		}
		else
		{
			throw new InvalidAmountException("Amount should be greater than 0");
		}
	}
	
	void withdraw(double amount)
	{
		if(amount > 0)
		{
			
			if(amount <= balance)
			{
				balance -= amount;
				System.out.println("Withdrawn :"+balance);
			}
			else
			{
				throw new InsufficientBalanceException("Insufficient amount in your bank");
			}
		}
		else
		{
			throw new InvalidAmountException("Amount should be greater than 0");
		}
	}
	
	
	
	void checkAge()
	{
		int age = 13;
		
		if(age >= 18)
		{
			System.out.println("Eligible for Driving ...");
		}
		else
		{
			//Console 
			//Send this to the Client - Browser
			throw new AgeNotValidException("Not Eligible for driving");  //Advance java - postman
		}
	}
	
	public static void main(String[] args) {
		
		Aadi aadi=new Aadi();
		 try {
//		aadi.checkAge();
//			 aadi.deposit(0);
			 aadi.withdraw(3000);
		 }catch(AgeNotValidException |InvalidAmountException | InsufficientBalanceException a)
		 {
			 System.out.println(a.getMessage());
		 }
	}

}
