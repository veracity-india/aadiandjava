package in.aadiandjava.conditionalstatements;

import java.util.Scanner;

public class ELSEIF {

	public static void main(String[] args) {
		
		//AI cant replace developer ==JOBS will increase  35 Years Of Experice
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Product Price...");
		
		double price=sc.nextDouble();
		
		if(price > 10000)
		{
			 double discount=price * 0.10;  //10%   // 1200
			
			 double finalPrice=price - discount;
			 
			 System.out.println("You Got 10% Discount  : "+discount);
			 
			 System.out.println("Your Final Price  : '"+price +" - "+discount+"' =   "+finalPrice);
		}
		
		else if(price < 10000 && price > 5000)
		{
			 double discount=price * 0.05;  //5%   // 1200
			 
			 double finalPrice=price - discount;
			 
			 System.out.println("You Got 5% Discount  : "+discount);
			 
			 System.out.println("Your Final Price  : '"+price +" - "+discount+"' =   "+finalPrice);

		}
		else if(price<5000 && price > 1000)
		{
			double discount=price * 0.02;  //2%   // 1200
			 
			 double finalPrice=price - discount;
			 
			 System.out.println("You Got 2% Discount  : "+discount);
			 
			 System.out.println("Your Final Price  : '"+price +" - "+discount+"' =   "+finalPrice);

		}
		else
		{
			System.out.println("No Discount");
		}
		
//		System.out.println("Enter your marks...");
		
//		double marks=sc.nextDouble();
//		
//		
//		if(marks > 90)
//		{
//			System.out.println("Grade A");
//		}
//		else if(marks < 90 && marks > 70)
//		{
//			System.out.println("Grade B");
//		}
//		else if(marks < 70 && marks  > 50)
//		{
//			System.out.println("Grade C");
//		}
//		else
//		{
//			System.out.println("Fail");
//		}
	}
}
