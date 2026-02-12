package Average;

import javax.swing.JOptionPane;

public class Average {

	public static void main(String[] args) {
		//double variables for 3 decimals
		double n1, n2, n3;
		//double variable to hold sum of decimals
		double sum;
		//double variable to hold average
		double avg;
		
		//strings for input and output
		String in,out;
		
		//get decimals from user
		in = JOptionPane.showInputDialog("Enter a number:");
		//convert input to a double
		n1 = Double.parseDouble(in);
		
		//get decimals from user
		in = JOptionPane.showInputDialog("Enter a number:");
		//convert input to a double
		n2 = Double.parseDouble(in);
		
		//get decimals from user
		in = JOptionPane.showInputDialog("Enter a number:");
		//convert input to a double
		n3 = Double.parseDouble(in);
		
		//compute sum
		sum = n1 + n2 + n3;
		
		//compute average
		avg = sum / 3.0;
		
		//construct out string
		out = "The sum of " + n1 + ", " + n2 + " and " + n3 + " is " + sum + "\n";
		out = out + "The average of " + n1 + ", " + n2 + " and " + n3 + " is " + avg;
		
		//display out string
		JOptionPane.showMessageDialog(null, out);
		
		//exit
		System.exit(0);
	}

}
