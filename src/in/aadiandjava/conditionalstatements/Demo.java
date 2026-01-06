package in.aadiandjava.conditionalstatements;
import java.util.Scanner;
public class Demo {

	//50000 6 month = Puneri pattern PVT LTD   140000 
	//
	// 10 times  SKILL
	//
	public static void main(String[] args) {
		
		String username;
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your username : ");
		
		username=sc.nextLine();
		  //2 < 3
		if(username.length() < 5)
		{
			System.err.println("Username should be atleast 5 or more charaters");
			return;  //it will stop the exection of method
		} //stop
		
		if(username.length()>=5)
		{
			System.out.println("Username is correct  :"+username);
		}
		
		System.out.println("Enter Your Password   :");
		
		String password=sc.nextLine();
		
		if(password.length()<8)
		{
			System.err.println("Invalid password  .!!! password should be atleast 8 or more characters");
		}
		
		if(password.length()>=8)
		{
			System.out.println("Your Password is : "+password);
		}
		
		
		if(username.equals("aadiandjava")  && password.equals("aadi@1234"))
		{
			System.out.println("Login Successfulll");
			
		}
		
		if(!username.equals("aadiandjava")  || !password.equals("aadi@1234"))
		{
			System.out.println("Login Failed");
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		//Validation 
		
		
//		String name1 ="Aadiandjava";
//		
//		String name2="Aadiandjava";
		
		
//		System.out.println(name1.equals(name2));//it will check both string are same or not
		
//		System.out.println(name1.length()); //count the characters
//		
//		
//		System.out.println(name2.length());
		
//		Scanner x=new Scanner(System.in);
//		
//		System.out.println("Enter Your Marks...");
//		
//		float marks=x.nextFloat();
//		
//		if(marks  > 95)
//		{
//			System.out.println("OutStanding...");
//		}
//		
//		if(marks > 75  && marks < 95)
//		{
//			System.out.println("Excellent ");
//		}
//		
//		if(marks  > 55  && marks  < 75)
//		{
//			System.out.println("Good");
//		}
//		
//		if(marks  > 35 && marks < 55)
//		{
//			System.out.println("poor");
//		}
//		
//		if(marks  > 15  && marks < 35)
//		{
//			System.out.println("Very Poor");
//		}
//		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		Scanner s=new Scanner(System.in);
//		
//		System.out.println("Enter numberr ");
//		
//		int i=s.nextInt();
		
//		byte b=s.nextByte();
		
//		short ss=s.nextShort();
		
//		float f=s.nextFloat();
//		
//		double d=s.nextDouble();
//		
//		long l=s.nextLong();
//		
//		boolean b=s.nextBoolean();

		
//		//next  => read string without space
//		
//		//nextLine => read string with space
//		System.out.println("Enter Your Name  ");
//		
//		String name=s.nextLine(); //to read the String value
//		
//		System.out.println("Your Name is  :"+name);
		
		
		
//		Scanner s=new Scanner(System.in);
//		
//		System.out.println("Enter a Number ");
//		
//		int num;
//		
//		num = s.nextInt(); //calling Scanner Class method to read int type value
//		
//		System.out.println("Entered Number is   :"+num);
		
//		int num=0;
//		
//		if(num > 0)
//		{
//			System.out.println("Number is positive");
//		
//		}
//		
//		if(num < 0)
//		{
//			System.out.println("Number is Negative");
//		}
//		
//		if(num==0)
//		{
//			System.out.println("Number is zero");
//		}
//		
		
		
		
//		int x=10;
//		
//		if(x==20)
//		{
//			System.out.println("Hello");
//			System.out.println("Thank you");
//		}
//		
//		System.out.println("Hii");
//		System.out.println("Bye");
		
//		int age=84;
//		
//		if(age < 10)
//		{
//			System.out.println("You are Child");
//		}
//		
//		if(age > 18  && age < 35)
//		{
//			System.out.println("You are young");
//		}
//		
//		if(age > 60)
//		{
//			System.out.println("You are old");
//		}
//		
		
		// 100
		
		//<  - less than
		
		//> - greater than
		
		//< less than
		
//		int age=8;
		
//		if(age >= 18)
//		{
//			System.out.println("You are eligible for voting..");
//		}
//		
//		if(age < 18)
//		{
//			System.out.println("You are not eligible for voting..");
//		}
		
		
		
		
		
		
		
		
		
		
		
	}
}
