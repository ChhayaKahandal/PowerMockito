package com.example.demo;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.powermock.api.mockito.PowerMockito;

class PrivateMethodTest {

	//using powemockito
	@Test
	public void doWorkPowerMockitoTest() 
	{
		//object of our class
		PrivateMethod method=new PrivateMethod();
		
		//spy is used to test the private methods.
		PrivateMethod spy=PowerMockito.spy(method);
		
		//jevha pan spy call hoil tevha  "CHHAYA" return kr.
		PowerMockito.doReturn("CHHAYA").when(spy);
		
		
		//here we calling our public method.
		String actualResult=method.doWork("chhaya");
		String expectedResult="CHHAYA";
	    assertEquals(expectedResult,actualResult);
	}
	
	
	
	//using mockito
	@Test
	public void doWorkMockitoTest() 
	{
		//object of our class
		PrivateMethod method=new PrivateMethod();
		
		//spy is used to test the private methods.
		PrivateMethod spy=Mockito.spy(method);
		
		//jevha pan spy call hoil tevha  "CHHAYA" return kr.
		Mockito.doReturn("CHHAYA").when(spy);
		
		
		//here we calling our public method.
		String actualResult=method.doWork("chhaya");
		String expectedResult="CHHAYA";
	    assertEquals(expectedResult,actualResult);
	}
	
	

}
