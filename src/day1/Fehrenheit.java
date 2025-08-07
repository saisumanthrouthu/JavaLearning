package day1;

public class Fehrenheit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		float f=Float.parseFloat(args[0]);
		float c=Float.parseFloat(args[1]);
		float celsius=(f-32)*5/9;
		float fahrenheit=((9*c)/5)+32;
		System.out.println(celsius);
		System.out.println(fahrenheit);

	}

}
