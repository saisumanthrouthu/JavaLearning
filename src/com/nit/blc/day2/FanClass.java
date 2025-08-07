package com.nit.blc.day2;

public class FanClass 
{
	public String name;
	public String coil;
	public int Wings;
	
	public void detailsOfFan() {
		System.out.println("Fan Name    : "+name);
		System.out.println("Fan Coil    : "+coil);
		System.out.println("Fan Wings   : "+Wings);
		
		
	}
	public void switchOff() {
		System.out.println("Fan is switched ON");
	}
	public void sitchOn() {
		System.out.println("Fan is switched OFF");
	}
	

}
