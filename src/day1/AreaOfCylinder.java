package day1;

public class AreaOfCylinder {

	public static void main(String[] args) 
	{
		double r= Double.parseDouble(args[0]);
		double h= Double.parseDouble(args[1]);
		final double pi=3.14;
		double s=(((2*pi)*r)*h)+(((2*pi)*r)*r);
		System.out.println("Surface area of cylinder:"+s);
	}
}
