package com.polymorphism.overriding;

public class JavaDeveloper extends Employee {

	@Override
	void calculateSalary()
	 {
		 workingDays = 22;
		 
		 perDaySalary = 1150;
		 
		 totalSalalry = workingDays * perDaySalary;
		 
		 System.out.println("Total Salary of Java Developer  : "+totalSalalry);
	 }
	
	
	public static void main(String[] args) {
		
//		Employee e=new Employee();
//		e.calculateSalary();
		
//		JavaDeveloper j=new JavaDeveloper();
//		j.calculateSalary();
		
		//Upcasting VS DownCasting
		Employee emp = new JavaDeveloper();
		emp.calculateSalary();
	}
}
