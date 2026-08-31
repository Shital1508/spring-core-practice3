package com.payment;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	
	public static void main(String[] args) {
		
		ApplicationContext context=new ClassPathXmlApplicationContext("shital.xml ");
		
		Payment payment=context.getBean(Payment.class);
		payment.doPayment();
	}

}
