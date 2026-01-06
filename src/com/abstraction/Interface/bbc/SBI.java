package com.abstraction.Interface.bbc;

public class SBI implements Bank{

	@Override
	public void pay(double amount) {
		
		System.out.println("Payment done using SBI Bank Rs "+amount);
	}

}
