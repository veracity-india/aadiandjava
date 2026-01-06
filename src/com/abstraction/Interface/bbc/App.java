package com.abstraction.Interface.bbc;

public class App {

	public static void main(String[] args) {
		
//		SBI sbi=new SBI();
//		sbi.pay(1111);
//		
//		Axis axis=new Axis();
//		axis.pay(3222);
//		
//		HDFC hdfc=new HDFC();
//		hdfc.pay(4444);
		
//		Bank bank; //interface reference
//		
//		
//		bank = new HDFC();
//		bank.pay(1111);
		
		
		//Upcasting in Java
		Bank sbi= new SBI();
		sbi.pay(1111);
		
		Bank axis = new Axis();
		axis.pay(3333);
		
		Bank hdfc=new HDFC();
		hdfc.pay(2222);
	}
}
