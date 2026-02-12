import java.text.DecimalFormat;

import java.util.StringTokenizer;

import javax.swing.JOptionPane;

public class Statistics {
	//static references
	//default pattern for formatter
	private static String defaultPattern = "0.00";
	
	
	//instance references
	private double[] data;
	private double[] sortedData;
	private int decimalPlaces;
	private String pattern = defaultPattern;
	
	//instance formatter
	private DecimalFormat df = new DecimalFormat();
	
	//constructors
	public Statistics()
	{
		//get data from user
		String delim = JOptionPane.showInputDialog("What Delimeter are you using: ");
		
		String in = JOptionPane.showInputDialog("Enter your data seperated by " + delim + " :");
		
		StringTokenizer tokenizer = new StringTokenizer(in, delim);
		
		
		//get decimal places from user
		in = JOptionPane.showInputDialog("How many decimal places? (enter 1 or greater)");
		
		decimalPlaces = Integer.parseInt(in);
		
		if (!(decimalPlaces >= 1)) 
		{
			decimalPlaces = 1;
		}
		
		//build pattern dynamically
		pattern = "0.";
		
		for (int i = 0; i < decimalPlaces; i++)
		{
			pattern = pattern + "0";
		}
		
		
		//build the data array
		data = new double[tokenizer.countTokens()];
		
		for (int i = 0; i < data.length; i++)
		{
			data[i] = Double.parseDouble(tokenizer.nextToken().trim());
		}
		
		//sort the data array
		sortedData = data.clone();
		
		java.util.Arrays.sort(sortedData);
		
		//set the pattern
		df.applyPattern(pattern);
		
	}
	
	//use default pattern
	public Statistics(double[] data)
	{
		df.applyPattern(defaultPattern);
		
		decimalPlaces = df.getMaximumFractionDigits();
		
		this.data = data.clone();
		sortedData = data.clone();
		
		//sort the data
		java.util.Arrays.sort(sortedData);
		
	}
	
	//set custom pattern
	public Statistics(double[] data, String pattern)
	{
		//this assumes the pattern is valid, might break if it is not.
		this.pattern = pattern;
		//setup the formatter
		df.applyPattern(this.pattern);
		decimalPlaces = df.getMaximumFractionDigits();
		
		this.data = data.clone();
		sortedData = data.clone();
		
		
		//sort the data
		java.util.Arrays.sort(sortedData);
		
	}
	
	
	
	//instance methods
	//getters
	public double[] getOrigData()
	{
		//we don't want to return a reference to the private data
		//return a clone
		return data.clone();
	}
	
	public double[] getSortedData()
	{
		return sortedData.clone();
	}
	
	public int getDecimalPlaces()
	{
		return decimalPlaces;
	}
	
	public String getPattern()
	{
		return this.pattern;
	}
	
	public double findMin() 
	{
		return sortedData[0];
	}
	
	public double findMax() 
	{
		return sortedData[sortedData.length - 1];
	}
	
	public double findMean()
	{
		double sum = 0;
		
		for (int i = 0; i < data.length; i++)
		{
			sum = sum + data[i];
		}
		
		return sum/data.length;
		
	}
	
	public double findMedian()
	{
		double median = 0;
		
		int j = sortedData.length;
		
		//even case
		if (j % 2 == 0)
		{
			//we need the mean of the (j/2)th and (j/2 + 1)th elements
			//the (i)th element has index i -1
			
			median = (sortedData[j/2 - 1] + sortedData[j/2])/2;
		}
		else//odd case
		{
			//we need the [(j-1)/2 + 1]th element
			
			median = sortedData[(j-1)/2];
		}
		
		return median;
	}
	
	//print methods
	public String printData()
	{
		String out="";
		
		for(int i = 0; i < data.length; i++)
		{
			out = out + df.format(data[i]) + " ";
		}
		
		return out;
	}
	
	public String printSortedData()
	{
		String out ="";
		
		for(int i = 0; i < sortedData.length; i++)
		{
			out = out + df.format(sortedData[i]) + " ";
		}
		
		return out;
	}
	
	public String printMean()
	{
		return df.format(findMean());
	}
	
	public String printMedian()
	{
		return df.format(findMedian());
	}
	
	public String printMax()
	{
		return df.format(findMax());
	}
	
	public String printMin()
	{
		return df.format(findMin());
	}
	

	//static interface
	
	//setters
	public static void setPattern(String pattern)
	{
		//change default format pattern for Class
		defaultPattern = pattern;
	}
	
	public static double computeMin(double[] data)
	{
		Statistics stats = new Statistics(data);
		
		return stats.findMin();
	}
	
	public static double computeMax(double[] data)
	{
		Statistics stats = new Statistics(data);
		
		return stats.findMax();
	}
	
	public static double computeMean(double[] data)
	{
		Statistics stats = new Statistics(data);
		
		return stats.findMean();
	}
	
	public static double computeMedian(double[] data)
	{
		Statistics stats = new Statistics(data);
		
		return stats.findMedian();
	}
	
}
