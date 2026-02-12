import javax.swing.JOptionPane;
import java.text.DecimalFormat;

public class TestStatistics {

	public static void main(String[] args) {
		
		//call the zero parameter constructor which queries user for data
		Statistics stats = new Statistics();
		
		//construct output
		String out;
		out = "Original Data: \n";
		out = out + stats.printData() + "\n\n";
		
		out = out + "Results using Instance methods: \n\n";
		
		out = out + "Sorted Data: \n";
		out = out + stats.printSortedData() + "\n\n";
		
		out = out + "\n" + "Computed Values displayed to " + stats.getDecimalPlaces() + " decimal places: \n";
		out = out + "Min Value: " + stats.printMin() + "\n";
		out = out + "Max Value: " + stats.printMax() + "\n";
		out = out + "Mean: " + stats.printMean() + "\n";
		out = out + "Median: " + stats.printMedian() + "\n";
		out = out + "\n\n";
		
		//using static interface
		double[] data = stats.getOrigData();
		double[] sortedData = stats.getSortedData();
		
		//create a formatter
		DecimalFormat df = new DecimalFormat();
		
		df.applyPattern(stats.getPattern());
		
		//compute values using static methods and format for print
		String min = df.format(Statistics.computeMin(data));
		
		String max = df.format(Statistics.computeMax(data));
		
		String mean = df.format(Statistics.computeMean(data));
		
		String median = df.format(Statistics.computeMedian(data));
		
		//continue constructing output
		out = out + "Using Static Methods: \n\n";
		
		out = out + "Sorted Data: \n";
		
		for(int i = 0; i < data.length; i++)
		{
			out = out + df.format(sortedData[i]) + " ";
		}
		
		out = out + "\n\n";
		
		out = out + "min: " + min + "\n";
		
		out = out + "max: " + max + "\n";
		
		out = out + "mean: " + mean + "\n";
		
		out = out + "median: " + median;
		
		//display output
		JOptionPane.showMessageDialog(null, out);
	}
}
