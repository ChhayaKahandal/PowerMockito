package com.example.demo;

public class PrivateMethod
{
	public String doWork(String str)
	{
		String formatemsg=formatemsg(str);
		return formatemsg;
	}

	private String formatemsg(String str)
	{
		
		return str.toUpperCase();
	}

}
