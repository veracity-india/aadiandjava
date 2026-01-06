package com.exception;


public class Test {
	
	void add()
	{
		System.out.println(10+10);
	}
	
	//When .Class file Load in Memory 
	static void m1()
	{
		System.out.println("m1");
	}

	public static void main(String[] args) {
		
		Test t=new Test();
		t=null;
		
		t.m1();  // Object ----- Static 
		
//		String name="Ram";
//		name=null;
//		System.out.println();
		
//		try {
////		System.out.println(10/0);
////		String name="Ram";
////		name=null;
////		System.out.println(name.toUpperCase());
////		int numbers[]=new int[-1];
////		int nums[]= {1,2,4};
////		System.out.println(nums[10]);
//		Test t=new Test();
//		t=null;
//		t.add();
//		}
//		catch(ArithmeticException e)
//		{
//			System.out.println(e.getMessage());
//		}
//		catch(NullPointerException n)
//		{
//			System.out.println(n.getMessage());
//		}
//		catch(NegativeArraySizeException n)
//		{
//			System.out.println(n.getMessage());
//		}
//		catch(ArrayIndexOutOfBoundsException a)
//		{
//			System.out.println(a.getMessage());
//		}
		
		
//		try {
//			System.out.println(10/0);
////			String name="Ram";
////			name=null;
////			System.out.println(name.toUpperCase());
////			int numbers[]=new int[-1];
////			int nums[]= {1,2,4};
////			System.out.println(nums[10]);
////			Test t=new Test();
////			t=null;
////			t.add();
//			}
//			catch(ArithmeticException | NullPointerException | ArrayIndexOutOfBoundsException | NegativeArraySizeException e)
//			{
//				System.out.println(e.getMessage());
//			}
//			
		
//		ClassNotFoundException
//		
//		try {
//			System.out.println(10/0);
//			String name="Ram";
//			name=null;
//			System.out.println(name.toUpperCase());
//			int numbers[]=new int[-1];
//			int nums[]= {1,2,4};
//			System.out.println(nums[10]);
//			Test t=new Test();
//			t=null;
//			t.add();
//			}
//			catch(Exception e)
//			{
//				System.out.println(e.getMessage());
//			}
			
	}
}
