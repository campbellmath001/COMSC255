import javax.swing.JOptionPane;

public class TestSiblingExt {

	public static void main(String[] args) {
		//reference variables to hold input
		SiblingExt[] sibArray = new SiblingExt[3];
		
		
		//reference variable to hold output
		String out;
		
		//initialize siblings
		for(int i = 0; i < 3; i++) {
			sibArray[i] = new SiblingExt();
		}

		
		//find the index of youngest sibling
		int youngest = Sibling.findYoungest(sibArray);
		
		//find the index of lightest sibling
		int lightest = Sibling.findLightest(sibArray);
		
		//find the heaviest
		int tallest = SiblingExt.findTallest(sibArray);
		
		//display the youngest and lightest sibling
		out = "The lightest sibling: " + sibArray[lightest].getName() + " " + sibArray[lightest].getAge() + " " + sibArray[lightest].getWeight() + " " + sibArray[lightest].getHeight() + "\n";
		
		out = out + "The youngest sibling: " + sibArray[youngest].getName() + " " + sibArray[youngest].getAge() + " " + sibArray[youngest].getWeight() + " " + sibArray[youngest].getHeight() +"\n";
		
		out = out + "The tallest sibling: " + sibArray[tallest].getName() + " " + sibArray[tallest].getAge() + " " + sibArray[tallest].getWeight() + " " + sibArray[tallest].getHeight() +"\n";
		
		JOptionPane.showMessageDialog(null, out);
	}

}
