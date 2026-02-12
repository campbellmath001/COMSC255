import java.util.StringTokenizer;

import javax.swing.JOptionPane;

public class SiblingExt extends Sibling {
	
	private int height;
		
	public SiblingExt(String name, int age, int weight, int height)
	{
		super(name,age,weight);
		
		this.height = height;		
	}
	
	public int getHeight() {
		return height;
	}
	
	public double getWeightHeightRatio() {
		return getWeight()/height;
	}
	
	public static int findTallest(SiblingExt[] arr) {
		//find the index of tallest sibling
		int tallest = 0;
		
		for (int i = 1; i < arr.length; i++) {
			if (arr[tallest].getHeight() < arr[i].getHeight())
			{
				tallest= i;
			}
		}
		
		return tallest;
	}
	//static interface
	public static SiblingExt queryUser() {
		String in = JOptionPane.showInputDialog("Enter Name, Age, Weight: ");
		
		StringTokenizer stk = new StringTokenizer(in,",");
		
		String name = stk.nextToken().trim();
		
		int age = Integer.parseInt(stk.nextToken().trim());
		
		int weight = Integer.parseInt(stk.nextToken().trim());
		
		int height = Integer.parseInt(stk.nextToken().trim());
		
		return new SiblingExt(name, age, weight, height);
		
	}
}
