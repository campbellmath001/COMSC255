import javax.swing.JOptionPane;

public class TestLeapDay {

	public static void main(String[] args) {
		LeapDay day;
		
		//query user until valid day is entered
		do {
			day = new LeapDay();
			if(!day.isValid()) {
				JOptionPane.showMessageDialog(null, "Invalid Date entered.\nEnter valid Date");
			}
		} while(!day.isValid());
		
		String out;
		
		out = "Day number for " + day.getMonth() + "/" + day.getDay() + "/" + day.getYear() + " is " + day.findDayNum();
		
		JOptionPane.showMessageDialog(null, out);
		
	}

}
