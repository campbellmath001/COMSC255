import java.util.StringTokenizer;

import javax.swing.JOptionPane;

public class Sibling extends Object implements Status {
	
	//private instance references
	private String name;
	private int age;
	private int weight;
	
	//constructor
	public Sibling(String name, int age, int weight)
	{
		super();
		this.name = name;
		this.age = age;
		this.weight = weight;
	}
	
	//getters
	public String getName()
	{
		return name;
	}
	
	public int getAge()
	{
		return age;
	}
	
	public int getWeight()
	{
		return weight;
	}
	
	public static int findLightest(Sibling[] arr) {
		//return the index of the lightest sibling
		int lightest = 0;
		
		for(int i = 1; i < arr.length; i++) {
			if (arr[lightest].getWeight() > arr[i].getWeight())
			{
				lightest = i;
			}
		}
		return lightest;
	}
	
	public static int findYoungest(Sibling[] arr) {
		//return the index of the  youngest sibling
		int youngest = 0;
		
		for (int i = 1; i < arr.length; i++) {
			if (arr[youngest].getAge() > arr[i].getAge())
			{
				youngest = i;
			}
		}
		
		return youngest;
	}
	
	//static interface
	public static Sibling queryUser() {
		String in = JOptionPane.showInputDialog("Enter Name, Age, Weight: ");
		
		StringTokenizer stk = new StringTokenizer(in,",");
		
		String name = stk.nextToken().trim();
		
		int age = Integer.parseInt(stk.nextToken().trim());
		
		int weight = Integer.parseInt(stk.nextToken().trim());
		
		return new Sibling(name, age, weight);
		
	}
	
	//Status interface
	@Override
	public String getStatus() {
		String out = this.getClass().getName() + "\n";
		out = out + "name = " + this.getName() + ", ";
		out = out + "age = " + this.getAge() + ", ";
		out = out + "weight = " + this.getWeight();	
		return (out + "\n");
	}
}
