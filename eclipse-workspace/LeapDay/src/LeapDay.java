import javax.swing.JOptionPane;

public class LeapDay extends Day {
	private int year;
	
	public LeapDay() {
		//query user
		super(); //call to Day constructor

		year = Integer.parseInt(JOptionPane.showInputDialog("Enter year: "));
	}
	
	public LeapDay(int month, int day,  int year) {
		super(month, day);
		
		this.year = year;
	}
	
	public int getYear() {
		return year;
	}
	
	@Override
	public int findDayNum() {
		if (isLeapYear()) {
				daysPerMonth[1] = 29;
			}
		return super.findDayNum();
	}
	
	@Override
	public boolean isValid() {
		return isValidDay(getMonth(), getDay(), getYear());
	}
	
	//instance method
	public boolean isLeapYear() {
		return Day.isLeapYear(year);
	}
	
}
