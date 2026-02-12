import javax.swing.JOptionPane;

public class TestSibling {

	public static void main(String[] args) {
		//reference variables to hold input
		String name;
		int age,weight;
		
		//reference variable to hold output
		String out;
		
		//create sibling one
		name = JOptionPane.showInputDialog("Enter Name:");
		age = Integer.parseInt(JOptionPane.showInputDialog("Enter age: "));
		weight = Integer.parseInt(JOptionPane.showInputDialog("Enter weight: "));
		
		
		Sibling sib1 = new Sibling(name,age, weight);
		
		//create sibling 2
		name = JOptionPane.showInputDialog("Enter Name:");
		age = Integer.parseInt(JOptionPane.showInputDialog("Enter age: "));
		weight = Integer.parseInt(JOptionPane.showInputDialog("Enter weight: "));
		
		
		Sibling sib2 = new Sibling(name,age, weight);
		//create siblng 3
		name = JOptionPane.showInputDialog("Enter Name:");
		age = Integer.parseInt(JOptionPane.showInputDialog("Enter age: "));
		weight = Integer.parseInt(JOptionPane.showInputDialog("Enter weight: "));
		
		
		Sibling sib3 = new Sibling(name,age, weight);
		
		//find the youngest sibling
		Sibling youngest = sib1;
		if (youngest.getAge() > sib2.getAge())
		{
			youngest = sib2;
		}
		
		if (youngest.getAge() > sib3.getAge())
		{
			youngest = sib3;
		}
		
		//find the lightest sibling
		Sibling lightest = sib1;
		if (lightest.getWeight() > sib2.getWeight())
		{
			lightest = sib2;
		}
		
		if (lightest.getAge() > sib3.getWeight())
		{
			lightest = sib3;
		}
		
		//display the youngest and lightest sibling
		out = "The lightest sibling: " + lightest.getName() + " " + lightest.getAge() + " " + lightest.getWeight() + "\n";
		
		out = out + "The youngest sibling: " + youngest.getName() + " " + youngest.getAge() + " " + youngest.getWeight() + "\n";
		
		JOptionPane.showMessageDialog(null, out);
	}

}
