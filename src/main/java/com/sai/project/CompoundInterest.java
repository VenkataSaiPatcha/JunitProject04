package com.sai.project;

public class CompoundInterest 
{
	public double calculatingCompundInterest(double princAmt, double rate, double noOfTYear,double time)
	{
		if(princAmt<=0 || rate<=0 || noOfTYear<=0 || time<=0)
			throw new IllegalArgumentException("Invalid input");
		
		double amount = princAmt*(Math.pow(1+rate/noOfTYear, (noOfTYear*time)));
		double compoundInst = amount-princAmt;
		return compoundInst;	
	}

}
