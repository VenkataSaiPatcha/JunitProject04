package com.sai.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppTest 
{
	private static CompoundInterest cmp;
	@BeforeAll
	public static void setUpOnce()
	{
		cmp = new CompoundInterest();
	}
	@BeforeEach
	public void testBeforeExecute()
	{
		System.out.println("AppTest.testBeforeExecute()");
	}
	@Test
	public void testWithPositiveValues()
	{
		double excepted = 2184.02;
		double actual = cmp.calculatingCompundInterest(10000.0, 0.10, 4.0, 2.0);
		assertEquals(excepted, actual,0.1f);
	}
	@Test
	public void testWitNegativeValues()
	{
		assertThrows(IllegalArgumentException.class,
				()-> cmp.calculatingCompundInterest(10000.0, -0.10, -4.0, 2.0));
	}
	
	@Test
	public void testWitNoValues()
	{
		assertThrows(IllegalArgumentException.class, 
				()->cmp.calculatingCompundInterest(0, 0, 0, 0));
	}
	@AfterEach
	public void testAfterExecute()
	{
		System.out.println("AppTest.testAfterExecute()");
	}
	@AfterAll
	public static void tearDown()
	{
		cmp = null;
	}
  
}
