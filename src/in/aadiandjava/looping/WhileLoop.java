package in.aadiandjava.looping;

import java.util.Scanner;

public class WhileLoop {
	
	public static void main(String[] args) {
		
//		for(int i=1;i<=10;i++)
//		{
//			System.out.println("Ram");
//		}
		
		//When we know how many times We want iterate our Loop then go for Loop
		
		// FIle Handling , Database -> DB - 100
		
		
		
//		int i=1;
//		while(i<=10)
//		{
//			System.out.println("Ram");
//			i++;
//		}
		
		//When we dont know how many time we want to iterate our loop then go for while loop
	
		//DB - ?   File Handling 
		
		//For Loop ------------------ While Loop
//		int i=1;
//		while(i<=100)
//		{
//			if(i % 2!=0)
//			{
//			System.out.println(i);
//			}
//			i++;
//		}
		
		//Infinite
//		int i=1;
//		while(i<=10)
//		{
//			System.out.println("Ram");
//		}
		
		//Infinite
//		int i=1;
//		while(i>=19)  //false
//		{
//			System.out.println("Ram");
//		}
//		
		//1 Ram
		//Infinte
		//No OP
		//Compilation errro
		
		int attempts = 0;   //Enter the Pin for 3 times
		
		Scanner sc=new Scanner(System.in);
		
		int pin=1212;
		
		double balance=5000;
		 // 0 < 3
		// 1 < 3
		// 2 < 3
		// 3 < 3
		
		
		//Nested while Loop
		
		while(attempts < 3)
		{
			System.out.println("Enter Your Pin...");
			int userPin=sc.nextInt();
			if(userPin == pin)
			{
				System.out.println("Pin Verified...✅");  //windows + .
				
				System.out.println("Welcome to the Bank App...\n");
				
				while(true)
				{
					
				System.out.println("1.Check Balance");
				System.out.println("2.Deposit");
				System.out.println("3.Withdraw");
				System.out.println("4.Exit");
				
				System.out.println("\nEnter Your Choice");
				int choice=sc.nextInt();
				
				if(choice == 1)
				{
					System.out.println("Your Balance  : "+balance);
				}
				else if(choice == 2)
				{
					System.out.println("Enter the Amount ....");
					int amount=sc.nextInt();
					if(amount > 0)
					{
						balance += amount;
						System.out.println("Deposit Success  : After Deposit Balance Rs = "+balance );
					}
					else
					{
						System.out.println("Invalid amount");
					}
							
				}
				else if(choice == 3)
				{
					System.out.println("Enter the Amount ....");

					int amount=sc.nextInt();
					if(amount > 0)
					{
						if(amount <= balance)
						{
							balance -= amount;
							
							System.out.println("Withdraw Success  , Balance After Withdraw  : "+balance);
						}
						else
						{
							System.out.println("Insufficient funds");
						}
					}
					else
					{
						System.out.println("Invalid amount");
					}
				}
				else if(choice == 4)
				{
					System.out.println("Thank your for using our App..");
					break;
				}
				else
				{
					System.out.println("Invalid choice...");
					
					
				}
				
				
				 //Stop the Loop
//				return // stop the method 
			   }
				
				break;
			}
			else
			{
				attempts++; //increase the value 1
				System.out.println("Incorrect Pin ... Attempts Left  : "+(3-attempts));
				if(attempts == 3)
				{
					System.out.println("Account Locked due to Multiple Incorrect attempts...");
				}
				
			}
			
		}
		
		
		
		
		
	}

}
