public class Statistics {
	//instance references
	private double[] data;
	private double[] sortedData;
	
	//constructor
	public Statistics(double[] data)
	{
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
		if(j % 2 == 0)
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
	
	public String printData()
	{
		String out="";
		
		for(int i = 0; i < data.length; i++)
		{
			out = out + data[i] + " ";
		}
		
		return out;
	}
	
	public String printSortedData()
	{
		String out ="";
		
		for(int i = 0; i < sortedData.length; i++)
		{
			out = out + sortedData[i] + " ";
		}
		
		return out;
	}
	
	
}
