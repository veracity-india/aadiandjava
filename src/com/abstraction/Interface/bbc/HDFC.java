package com.abstraction.Interface.bbc;

public class HDFC  implements Bank{

	@Override
	public void pay(double amount) {
		
		System.out.println("Payment done using HDFC  Bank "+amount);
	}

}
