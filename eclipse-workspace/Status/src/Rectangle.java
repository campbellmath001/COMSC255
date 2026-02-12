import java.util.StringTokenizer;

import javax.swing.JOptionPane;

public class Rectangle implements Status {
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
	
	//static interface
	public static Rectangle queryUser() {
		String in = JOptionPane.showInputDialog("Enter length, width: ");
		
		StringTokenizer stk = new StringTokenizer(in,",");
		
		double length = Double.parseDouble(stk.nextToken().trim());
		
		double width = Double.parseDouble(stk.nextToken().trim());
		
		return new Rectangle(length,width);
	}
	
	//Status Interface

	public String getStatus() {
		String out = this.getClass().getName() + "\n";
		out = out + "length = " + this.getLength() + ", ";
		out = out + "width = " + this.getWidth();
		return (out + "\n");
	}
}
