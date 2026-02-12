import java.text.DecimalFormat;

import javax.swing.JOptionPane;

public class TestStatistics {

	public static void main(String[] args) {
		int count = 0;
		String in;
		
		in = JOptionPane.showInputDialog("How many data items in the set?");
		
		count = Integer.parseInt(in);
		
		//create array to hold the data
		
		double[] data = new double[count];
		
		String out = "Enter Data Element ";
		
		//loop to collect data elements
		for(int i = 0; i < count; i++)
		{
			in = JOptionPane.showInputDialog(out + (i + 1));
			data[i] = Double.parseDouble(in);
		}
		
		//create a new Statistics object by passing the data to the constructor		
		Statistics stats = new Statistics(data);
		
		//formatter for the mean
		DecimalFormat df = new DecimalFormat();
		
		df.applyPattern("0.00");
		
		
		
		//construct output
		out = "Original Data: \n";
		out = out + stats.printData() + "\n";
		out = out + "Sorted Data: \n";
		out = out + stats.printSortedData() + "\n";
		out = out + "Min Value: " + stats.findMin() + "\n";
		out = out + "Max Value: " + stats.findMax() + "\n";
		out = out + "Mean: " + df.format(stats.findMean()) + "\n";
		out = out + "Median: " + stats.findMedian() + "\n";
		
		//display output
		JOptionPane.showMessageDialog(null, out);
		
		
		
	}

}
