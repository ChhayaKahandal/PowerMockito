package com.example.demo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.powermock.api.mockito.PowerMockito;

class DonothingTest {

	@Test
	public void doprocesstest() 
	{
		Donothing mock=PowerMockito.mock(Donothing.class);
		PowerMockito.doNothing().when(mock);
		mock.doprocess();
	}

}
