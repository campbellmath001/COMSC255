import javax.swing.JOptionPane;

public class TestDay {

	public static void main(String[] args) {
		Day day;
		int  dayOfYear, year;
		
		//query user until a valid date is entered
		do {	
			day = new Day();
			
			year = Integer.parseInt(JOptionPane.showInputDialog("Enter year: "));
			
			if (!Day.isValidDay(day.getMonth(), day.getDay(), year)) {
				//not a valid date
				JOptionPane.showMessageDialog(null, "Invalid Date entered.\nEnter valid Date");
			}
		} while(!Day.isValidDay(day.getMonth(), day.getDay(), year));
	
		dayOfYear = day.findDayNum();
		
		if (Day.isLeapYear(year) && (day.getMonth() > 2)) {
			dayOfYear++;
		}
		
		String out;
		
		out = "Day number for " + day.getMonth() + "/" + day.getDay() + " is " + dayOfYear;
		
		JOptionPane.showMessageDialog(null, out);

	}

}
