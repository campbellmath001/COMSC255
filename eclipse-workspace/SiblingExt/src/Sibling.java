import javax.swing.JOptionPane;

public class Sibling extends Object {
	
	//private instance references
	private String name;
	private int age;
	private int weight;
	
	//constructor
	public Sibling() {
		//query user
		name = JOptionPane.showInputDialog("Enter Name:");
		age = Integer.parseInt(JOptionPane.showInputDialog("Enter age: "));
		weight = Integer.parseInt(JOptionPane.showInputDialog("Enter weight: "));
	}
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
}
