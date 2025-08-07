package TestBlc;

public class RectangleTest 
{
	double height;
	double width;
	
	
	public RectangleTest(double height, double width) {
		super();
		this.height = height;
		this.width = width;
	}
	
	public double getarea()
	{
		return height*width;
		
	}
	public double getPerimeter()
	{
		return 2*(height*width);
	}
	
	

}
