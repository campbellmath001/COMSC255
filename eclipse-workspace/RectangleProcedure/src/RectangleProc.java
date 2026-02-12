import javax.swing.JOptionPane;

public class RectangleProc {

	public static void main(String[] args) {
		//variables for input/output
		String in, out;
		//variables to hold parsed input
		double length, width;
		//variables to hold output
		double area, perimeter;
		
		//get length
		in = JOptionPane.showInputDialog("Enter length: ");
		
		//parse input
		length = Double.parseDouble(in);
		
		//get width 
		in = JOptionPane.showInputDialog("Enter width: ");
		
		width = Double.parseDouble(in);
		
		//compute area
		area = computeArea(length, width);
		//compute perimeter
		perimeter = computePerim(length, width);
		
		//display results
		out = "length: " + length + "\n";
		out = out + "width: " + width + "\n";
		out = out + "area: " + area + "\n";
		out = out + "perimeter " + perimeter;
		
		JOptionPane.showMessageDialog(null, out);
		
	}
	
	public static double computeArea(double length, double width)
	{
		//create variable to store area
		double area;
		
		//calculate area
		area = length*width;
		
		return area;
	}
	
	public static double computePerim(double length, double width)
	{
		double perim;
		
		perim = 2*length + 2*width;
		
		return perim;
	}
}
