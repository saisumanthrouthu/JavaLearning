package SwitchCases;

import java.util.Scanner;

public class DayFinder {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the day :");
		String dayinput = sc.nextLine().toLowerCase();
		switch(dayinput) {
		
		case "monday"->System.out.println("MONDAY is a Weekday");
		case "tuesday"->System.out.println("Tuesday is a Weekday");
		case "wednesday"->System.out.println("Wednesday is a Weekday");
		case "thursday"->System.out.println("THURSDAY is a Weekday");
		case "friday"->System.out.println("Friday is a Weekday");
		case "saturday"->System.out.println("Saturday is a Weekend");
		case "sunday"->System.out.println("Sunday is a Weekend");
		default->System.out.println("Invalid Day");
		
		}
		sc.close();

	}

}
