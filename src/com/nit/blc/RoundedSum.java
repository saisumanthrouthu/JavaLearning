package com.nit.blc;

public class RoundedSum {

	public static void sumOfRoundedValues(int a,int b,int c) 
	{
		int r1,r2,r3,d1,d2,d3;
		r1=a%10;
		r2=b%10;
		r3=c%10;
		d1=a/10;
		d2=b/10;
		d3=c/10;
		int d=(r1<5)?(d1*10):(d1+1)*10;
		int e=(r2<5)?(d2*10):(d2+1)*10;
		int f=(r3<5)?(d3*10):(d3+1)*10;
		int sum=d+e+f;
		System.out.println(sum);
		
		
		
		
		
		

	}

}
