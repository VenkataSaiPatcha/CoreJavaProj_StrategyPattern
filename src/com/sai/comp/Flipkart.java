package com.sai.comp;

import java.util.Arrays;
import java.util.Random;

public final class Flipkart
{
	// Has A property
	private Courier courier;
	
	public void setCourier(Courier courier)
	{
		System.out.println("Flipkart.setCourier()");
		this.courier = courier;
	}
	public String shooping(String []iteams, double prices[])
	{
		double billAmount = 0.0;
		for(double p:prices)
		{
			billAmount = billAmount+p;
		}
		int oId = new Random().nextInt(1000);
		String message = courier.deliver(oId);
		return Arrays.toString(iteams)+" iteams with bill amount ::"+billAmount+"----- :"+message;
		
	}
}
