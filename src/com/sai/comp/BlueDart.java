package com.sai.comp;

// dependent class 01
public final class BlueDart implements Courier
{
	@Override
	public String deliver(int oID) 
	{
		return "Order iteams are kept for delivery by BlueDart";
	}
}
