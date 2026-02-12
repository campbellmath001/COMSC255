
public class Rectangle {
	//length and width fields
	private double length, width;
	
	//constructor
	public Rectangle (double l, double w)
	{
		length = l;
		width = w;
	}
	
	//accessor methods
	public double getLength ()
	{
		return length;
	}
	
	public double getWidth () 
	{
		return width;
	}
	
	//computeArea method
	public double computeArea ()
	{
		return length*width;
	}
	
	//computePerim method
	public double computePerim ()
	{
		return 2*length + 2*width;
	}
}
