package com.nit.ele.day2;
import java.util.*;

import com.nit.blc.day2.FanClass;

public class FanMain {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		
		FanClass f= new FanClass();
	   f.name=sc.nextLine();
	   f.coil=sc.nextLine();
	   f.Wings=sc.nextInt();
	   
	    f.detailsOfFan();
		f.switchOff();
		f.sitchOn();
		
		sc.close();
		

	}

}
