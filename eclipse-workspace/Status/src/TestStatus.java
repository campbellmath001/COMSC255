import javax.swing.JOptionPane;

public class TestStatus {

	public static void main(String[] args) {

		Status[] polymorphArray = new Status[6];
		
		//populate array
		polymorphArray[0] = Rectangle.queryUser();
		polymorphArray[1] = Rectangle.queryUser();
		polymorphArray[2] = Rectangle.queryUser();
		
		polymorphArray[3] = Sibling.queryUser();
		polymorphArray[4] = Sibling.queryUser();
		
		polymorphArray[5] = Student.queryUser();

		//display status of each object
		for(Status obj : polymorphArray) {
			obj.displayStatus();
		}
		//polymorphic loop to build output string
		String out = "";
		
		for(Status obj: polymorphArray) {
			out = out + obj.getStatus() + "\n";
		}
		
		//output string
		JOptionPane.showMessageDialog(null, out);
		
		
	}

}
