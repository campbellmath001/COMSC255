import javax.swing.JOptionPane;

public class SiblingExt extends Sibling {
	
	private int height;
	
	public SiblingExt() {
		super();
		height =Integer.parseInt(JOptionPane.showInputDialog("Enter height: "));
	}
	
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
}
