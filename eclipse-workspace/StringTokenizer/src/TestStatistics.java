import javax.swing.JOptionPane;

public class TestStatistics {

	public static void main(String[] args) {
		
		//call the zero parameter constructor which queries user for data
		Statistics stats = new Statistics();
		
		//construct output
		String out;
		out = "Original Data: \n";
		out = out + stats.printData() + "\n";
		out = out + "Sorted Data: \n";
		out = out + stats.printSortedData() + "\n";
		out =  out + "\n" + "Computed Values displayed to " + stats.getDecimalPlaces() + " decimal places: \n";
		out = out + "Min Value: " + stats.printMin() + "\n";
		out = out + "Max Value: " + stats.printMax() + "\n";
		out = out + "Mean: " + stats.printMean() + "\n";
		out = out + "Median: " + stats.printMedian() + "\n";
		
		//display output
		JOptionPane.showMessageDialog(null, out);
	}
}
