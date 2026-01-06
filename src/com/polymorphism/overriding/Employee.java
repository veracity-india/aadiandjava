package com.polymorphism.overriding;

public class Employee {
	
	

	int workingDays;
	double totalSalalry;
	int perDaySalary;
	 void calculateSalary()
	 {
		  workingDays=22;
		 
		  perDaySalary=750;
		 
		  totalSalalry = workingDays * perDaySalary;
		 
		 System.out.println("Total Salary of Employee  : " +totalSalalry);
	 }
}
