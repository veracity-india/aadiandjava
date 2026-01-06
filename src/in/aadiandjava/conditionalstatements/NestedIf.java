package in.aadiandjava.conditionalstatements;

import java.util.Scanner;

public class NestedIf {
	
	
	public static void main(String[] args) {
		
		
		//Ecommerce Application (Use if , if else , else if , nested if)
		
		//Task
		
		//Product - Buy 
		//3 Task
		
		//1.Show the ProductList to User  Laptop (10)
		//2.Take some variable => walletBalance = 5000 , stock = 10
		//3.You need to give the discount -> > 10000 => 10%   > 5000 => 5%  2000> -> 2%
		//4.add walletBalance 
		//5.Final Reciept => ProductName , Discount , Qunatity , FinalPrice
		
		//Course = 8LPA Fresher TK-50k = 1Task - HYD-25k - 6 Hours 
		
		//Course + Efforts => JOB
		
		//Course => NO JOB
		
		
		int pin=1212;
		
		Scanner sc=new Scanner(System.in);
		
		
		System.out.println("Enter Your 4 Digit Pin...");
		
		int userPin=sc.nextInt();
		
		if(userPin==pin)
		{
			double balance=1000;
			
			System.out.println("Pin Verified Sucess....\n");
			
			System.out.println("Welcome to Bank App\n");
			
			System.out.println("1.Check Balance ");
			System.out.println("2.Deposit");
			System.out.println("3.Withdraw");
			System.out.println("4.Exit");
			
			System.out.println("\nEnter Your Choice...");
			
			int choice=sc.nextInt();
			
			if(choice==1)
			{
				System.out.println("Your Balance  = "+balance);
			}
			else if(choice==2)
			{
				System.out.println("Enter Amount for Deposit...");
				int deposit=sc.nextInt();
				
				if(deposit >  0)
				{
				
				balance += deposit;
				System.out.println("Added Balance '"+deposit+" RS'");
				System.out.println("Deposit Success : "+balance);
				}
				else
				{
					System.out.println("Enter Valid Amount");
				}
			}
			else if(choice==3)
			{
				System.out.println("Enter amount for withdraw...");
				
				int withdraw=sc.nextInt();
				
				if(withdraw > 0)
				{
					if(withdraw <= balance)
					{
						balance -= withdraw;
						
						System.out.println("Withdraw Success  : "+balance);
					}
					else
					{
						System.out.println("Insufficient balance");
					}
				}
				else
				{
					System.out.println("Enter Valid Amount");
				}
			}
			else if(choice==4)
			{
				System.out.println("Thank Your for using Bank App");
			}
			else
			{
				System.out.println("Enter valid choice from (1-4)");
			}
		}
		else
		{
			System.out.println("Incorrect PIN...");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		int num=10;
//		
//		if(num > 100)   //outer if
//		{
//			System.out.println("Outer if");
//			if(num > 100)  //inner if 
//			{
//				System.out.println("Inner if");
//			}
//			else if(num==10)
//			{
//				System.out.println("else if inner");
//			}
//			else  //inner else
//			{
//				System.out.println("Inner else");
//			}
//		}
//		else if(num == 40)
//		{
//			System.out.println("outer else if");
//		}
//		else  //outer else
//		{
//			System.out.println("Outer else");
//		}
	}

}
