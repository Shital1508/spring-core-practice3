package com.payment;

public class Payment {
	
	IPayment payment;
	
	//Setter Method level Injection
	
//	public void setPayment(IPayment payment)
//	{
//		this.payment=payment;
//	}
//	
	
	
	public Payment(IPayment payment)
	{
		this.payment=payment;
	}
	
	public void doPayment()
	{
		payment.pay();
		System.out.println("Payment Successful.. Thank You❤️");
	}

}
