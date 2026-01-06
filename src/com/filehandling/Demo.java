package com.filehandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Demo {
	
	  int id;
	  String name;
	  String address;
	
	public static void main(String[] args) {
		
		Demo d=new Demo();
		d.id=1;
		d.name="Ram";
		d.address="Pune";
		
		Demo d2=new Demo();
		d2.id=2;
		d2.name="shyam";
		d2.address="mumbai";
		FileWriter fw = null;
		try {
		
			//close - risk of security
			  fw = new FileWriter("C:\\Users\\HP\\Desktop\\CODE\\Aadiandjava\\welcome.txt");

			int numbers[]= {10,20,40,50,60};
			
			for (int i = 0; i < numbers.length; i++) {
				
				fw.write("\nAt Index  "+i +" : "+numbers[i]);
			}
			
//			for(int i=1;i<=100;i++)
//			{
//				fw.write("\nWelcome to Aadiandjava");
//			}
			
			//I want to store 100 Random Numbers in File - Assignment
			
			//Store 5 Employee Objects in File
			
			//Store 5 Book Object in File
			
			//Store 5 User Object in File
				
			
			
			
			//		    fw.write(" I am from pune");
//			fw.write("\nID      : "+d.id);
//			fw.write("\nName    :" +d.name);
//			fw.write("\nAddress : "+d.address);
//			
//			fw.write("\n============================");
//			
//			fw.write("\nID      : "+d2.id);
//			fw.write("\nName    :" +d2.name);
//			fw.write("\nAddress : "+d2.address);
		    fw.flush();//to save the data
//		    
		    System.out.println("Data written");
			
		}catch (IOException e) {
			e.printStackTrace();
		}finally  //it is used to close the resources - File , DB connection
		{
			try {
			fw.close();
			}catch (IOException e) {
				e.printStackTrace();
			}
		}
		
		//finally should be write with catch or try block
		

		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		File file = new File("C:\\Users\\HP\\Desktop\\CODE\\Aadiandjava\\student.txt");
//		
//		try {
//		
//			if(file.createNewFile())
//			{
//				System.out.println("file created");
//				// this method is used to crete file
//			}
//			else
//			{
//				System.out.println("file already exist");
//			}
//		
//		}catch(IOException i)
//		{
//			System.out.println(i.getMessage());
//		}
	}

}
