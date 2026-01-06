package com.abstraction.Interface.bbc;

public class Axis implements Bank {

	@Override
	public void pay(double amount) {
		
		System.out.println("Payment done using Axis Bank Rs "+amount);
		
	}

}
