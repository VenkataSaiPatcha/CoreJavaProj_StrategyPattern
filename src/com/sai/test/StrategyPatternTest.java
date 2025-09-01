package com.sai.test;

import com.sai.comp.Flipkart;
import com.sai.factory.FlipkartFactory;

public class StrategyPatternTest 
{
	public static void main(String[] args) 
	{
		Flipkart flipkart = FlipkartFactory.getInstance("bluedart");
	String message =	
			flipkart.shooping(new String[] {"shirt","trouser"}, new double[] {5000.0,60000.0});
		System.out.println(message);
	}

}
