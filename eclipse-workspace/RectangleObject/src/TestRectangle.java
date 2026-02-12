
import javax.swing.JOptionPane;

public class TestRectangle {

	public static void main(String[] args) {
		//declare object reference variables for the rectangle objects
		Rectangle r1, r2;
		
		//declare variables for in and out
		String in,out;
		
		//variable to hold parsed input data
		double length, width;
		
		//create the first rectangle object	
		in = JOptionPane.showInputDialog("Input the length of the First Rectangle");
		
		length = Double.parseDouble(in);
		
		in =  JOptionPane.showInputDialog("Input the width of the First Rectangle");
		
		width = Double.parseDouble(in);
	
		r1 = new Rectangle (length, width);
		
		//create the second rectangle object
		in = JOptionPane.showInputDialog("Input the length of the second Rectangle");
		
		length = Double.parseDouble(in);
		
		in =  JOptionPane.showInputDialog("Input the width of the second Rectangle");
		
		width = Double.parseDouble(in);
		
		r2 = new Rectangle (length, width);

		//consruct the output
		out = "First Rectangle: \n";
		out = out + "Length: " + r1.getLength() + "\n";
		out = out + "Width: " + r1.getWidth() + "\n";
		out = out + "Area: " + r1.computeArea() + "\n";
		out = out + "Perimeter: " + r1.computePerim() + "\n\n";
		
		out = out + "Second Rectangle: \n";
		out = out + "Length: " + r2.getLength() + "\n";
		out = out + "Width: " + r2.getWidth() + "\n";
		out = out + "Area: " + r2.computeArea() + "\n";
		out = out + "Perimeter: " + r2.computePerim();
		
		//display output
		JOptionPane.showMessageDialog(null, out);
		
		//end program
		System.exit(0);
	}

}
