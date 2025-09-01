package com.sai.factory;

import com.sai.comp.BlueDart;
import com.sai.comp.Courier;
import com.sai.comp.DTDC;
import com.sai.comp.Flipkart;

public class FlipkartFactory 
{
	public static Flipkart getInstance(String courierType)
	{
		Courier courier = null;
		if(courierType.equalsIgnoreCase("dtdc"))
			courier = new DTDC();
		else if(courierType.equalsIgnoreCase("bluedart"))
			courier = new BlueDart();
		else
			throw new IllegalArgumentException("Invalid courier type");
		
		Flipkart fpkt = new Flipkart();
		fpkt.setCourier(courier);
		return fpkt;
	}

}
